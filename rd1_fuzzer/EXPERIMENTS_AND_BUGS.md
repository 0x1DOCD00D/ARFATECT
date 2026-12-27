# ARFATECT RD1 Compiler Type-System Testing: Experiments and Confirmed Scala 3.10.1 Bugs

## 1. Motivation and Experimental Context

In ARFATECT's initial large-scale compiler verification (`specializer/artifacts/scala_3000/`), compiling 3,000 standalone Scala 3 programs exercised 18,015 `summon[... =:= ...]` checks under `scalac 3.10.1` and observed zero discrepancies. That outcome reflects the narrow feature slice covered by those 3,000 programs: monomorphic small-integer literals (`-2..7`) reduced through basic `scala.compiletime.ops.int` arithmetic (`+`, `-`, `*`, `/`, `%`, `<`, `<=`, `==`) with no floating-point or cross-numeric operations, no singleton runtime type tests, no `Null`/opaque/generic match-type interactions, no `inline match` boundary variation, and no `Tuple`/`NamedTuple` operations.

To evaluate ARFATECT's Research Direction 1 (RD1: execution-backed differential and boundary-variation metamorphic compiler testing) against a higher bar—comparable to cross-language compiler fuzzers such as CrossLangFuzzer (`arXiv:2606.28132`, which reported 32 confirmed bugs across five JVM compilers including 7 in Scala 3)—we designed and executed an expanded RD1 differential and boundary-variation fuzzer (`run_rd1_fuzzer.py`) targeting **Scala 3.10.1** (`Scala compiler version 3.10.1 -- Copyright 2002-2026, LAMP/EPFL`).

> **Scope and Provenance Note (Template-Based Probes vs. Automated VLP→TLP Translation):**
> The initial 2,506-check suite in `run_rd1_fuzzer.py` did **not** translate standalone VLPs through ARFATECT's existing first-order `Int` specializer (`specializer/refspec.py`), which currently supports only monomorphic integer/tuple/branch/loop IR. Instead, `run_rd1_fuzzer.py` directly emitted **parameterized Scala 3 test templates and type-system harnesses** instantiated with randomized and boundary inputs:
> - **`Bug01` and `Bug07`** were found by **paired VLP + TLP/`inline` templates** that simultaneously emit a VLP expression and its matching `compiletime.ops` or `inline match` counterpart (mirroring what an extended VLP→TLP translator emits, but generated as paired templates rather than parsed from standalone VLPs).
> - **`Bug02`, `Bug03`, `Bug04`, `Bug05`, `Bug06`, and `Bug08`** were found by **direct Scala 3 type-system / singleton / dependent match-type / `NamedTuple` harnesses** probing language features beyond `specializer/refspec.py`.
>
> Consequently, the template-based suite establishes that expanding RD1 beyond small `Int` arithmetic exposes genuine, zero-warning Scala 3.10.1 defects across 5 compiler root causes. **Section 8** then evaluates a genuine, air-gapped **end-to-end automated VLP-source-to-TLP translator** (`e2e_translator/`), confirming that **5 of the 8 bugs (`Bug01`, `Bug03`, `Bug04`, `Bug05`, `Bug07`) across 3 distinct root causes (`RC1`, `RC2`, `RC4`)** are reproduced automatically from randomly generated standalone Scala 3 VLP `.scala` files.

---

## 2. Experimental Methodology

### 2.1 Oracle and Verification Protocol

Every generated check compares one or more compile-time compiler behaviors against a live JVM execution oracle (`scala 3.10.1`) and/or an internal metamorphic peer:

1. **VLP-vs-TLP Differential Oracle:** Evaluates an expression at runtime on the JVM (VLP) and compares the result (including exact IEEE-754 bit patterns via `Double.doubleToRawLongBits` / `Float.floatToRawIntBits` and runtime class tags) against type-level evaluation via `scala.compiletime.ops.*`, match types, and `constValue`.
2. **Internal Multi-Evaluator Metamorphic Oracle:** Compares `scala.compiletime.ops` type-level reduction against `scalac`'s own `final val` constant folder, `inline if` constant folder, and live JVM execution.
3. **Boundary-Variation Metamorphic Oracle (`K1`–`K4`):** Lowers equivalent computations across four distinct compiler boundaries:
   - `K1`: Closed monomorphic match types;
   - `K2`: Higher-kinded type lambdas (`[X <: Int] =>> ...`) passed into abstract type-constructor holes (`Apply[F[_ <: Int] <: Int, X <: Int]`);
   - `K3`: Polymorphic singleton functions with contextual `given` / `=:=` and `ValueOf` evidence;
   - `K4`: `inline match` and `transparent inline` methods compared directly against identical non-inline `match` methods.
4. **Type-Soundness and Runtime Contract Oracle:** Executes well-typed, cast-free, warning-free Scala 3 programs on the JVM and checks for:
   - Runtime `java.lang.ClassCastException` on programs accepted with zero warnings;
   - Violations of the `isInstanceOf` safety contract (`x.isInstanceOf[T]` implies `x` has runtime type `T` and does not throw `ClassCastException` on unboxing/narrowing) and reflexivity (`v.isInstanceOf[v.type]` for non-null `v`);
   - Silent value corruption (e.g., sign-bit mutation `+0.0` → `-0.0`);
   - Inconsistency between field selection (`d.a`) and pattern destructuring (`val (a = x) = d`) on the same value.
5. **Strict Zero-Warning Verification:** Every candidate bug is minimized into a self-contained standalone `.scala` file in `reproducers/` and verified under **`scalac -Wall -Werror`** (strict warnings-as-errors) plus live JVM execution. We additionally inspect `-Vprint:patternMatcher,erasure` compiler ASTs and test `-Yexplicit-nulls` sensitivity where applicable.

### 2.2 Testing Families

With deterministic seed `--seed 42`, `run_rd1_fuzzer.py` generates and executes **2,506 checks** across six orthogonal families:

| Family | Checks | Scope and Feature Coverage |
|---|---:|---|
| `F1_OpsDifferential` | 606 | Randomized and boundary checks across all 7 `scala.compiletime.ops` packages (`int`, `long`, `float`, `double`, `string`, `boolean`, `any`), including `MinValue`/`MaxValue`, shift wraparound, `-0.0`, `±Infinity`, `NaN` generated via four distinct operations (`0.0/0.0`, `Inf - Inf`, `0.0 * Inf`, `1.0 % 0.0`), cross-numeric equality, Unicode `\u0000`, and regex `Matches`. |
| `F2_SingletonTypeTest` | 500 | Generic `[T]` and `opaque type` singleton pattern coercion (`List`/`Vector`/`Range`), cross-numeric literal singleton patterns (`1`, `1L`, `1.0`, `1.0f`, `'A'`, `"a"`, `true` against `Byte`, `Short`, `Int`, `Long`, `Float`, `Double`, `BigInt`, `BigDecimal`, `Char`), `.isInstanceOf[lit]` contract checks, signed-zero (`-0.0`/`0.0`, `Double`/`Float`) match types and sign-flip checks, and `NaN` match types. |
| `F3_NullAndDisjointness` | 200 | SIP-56 match-type provable disjointness over unrelated final classes (`String`, `Integer`, `java.lang.Double`, `java.lang.Boolean`), sealed hierarchies, and `null`-valued reference singletons (`a.type` vs. `b.type`). |
| `F4_BoundaryMetamorphic_K1_K4` | 600 | Randomized affine and recursive factorial programs lowered across `K1`/`K2`/`K3`/`K4` vs. JVM (500 checks), plus `K4` `inline match` / `transparent inline` vs. runtime `match` on `-0.0`/`0.0`, `NaN` (`final val` and `0.0/0.0`), and cross-numeric literals (100 checks). |
| `F5_TupleAndNamedTuple` | 450 | Randomized `Tuple` operations (`Size`, `Head`, `Last`, `Elem`, `Drop`) over lengths 1–8 and `TupleXXL` (25 elements) (350 checks), plus `NamedTuple` duplicate-field selector-vs-pattern checks and mismatched-arity `.reverse` checks (100 checks). |
| `F6_GadtAndPolyStress` | 150 | Randomized GADT evaluator (`Expr[A]`) and `PolyFunction` + `MatchType` extractor stress tests (baseline soundness control group). |

---

## 3. Aggregate Experimental Results

Running `python3 run_rd1_fuzzer.py --seed 42` on **Scala 3.10.1** produces the following measured results (archived verbatim in `results/rd1_fuzzer_report.json` and `results/rd1_family_summary.csv`):

| Family | Checks | Discrepancies | Bugs Triggered | Wall Time |
|---|---:|---:|---|---:|
| `F1_OpsDifferential` | 606 | 15 | `Bug01` | 1.74 s |
| `F2_SingletonTypeTest` | 500 | 241 | `Bug02`, `Bug03`, `Bug04`, `Bug05` | 1.67 s |
| `F3_NullAndDisjointness` | 200 | 100 | `Bug06` | 1.32 s |
| `F4_BoundaryMetamorphic_K1_K4` | 600 | 66 | `Bug07` | 1.78 s |
| `F5_TupleAndNamedTuple` | 450 | 100 | `Bug08` | 2.22 s |
| `F6_GadtAndPolyStress` | 150 | 0 | — | 1.51 s |
| **Total** | **2,506** | **522** | **8 bugs (5 distinct root causes)** | **10.25 s** |

All **8 standalone minimal reproducers** compile with **exit code 0 and 0 warnings under `scalac -Wall -Werror`** and reproduce deterministically on the JVM.

---

## 4. Root-Cause Taxonomy

To avoid inflating bug counts across shared compiler defects, Table 1 groups all 8 confirmed bugs under their **5 distinct compiler root causes (`RC1`–`RC5`)**:

| Root Cause | Compiler Mechanism / Subsystem | Confirmed Bugs | Discovery Harness | Reproduced E2E (`e2e_translator/`)? | Severity | Compiles `-Wall -Werror` |
|---|---|---|---|---|---|---|
| `RC1_OpsAnyNaN` | `scala.compiletime.ops.any` folds `==`/`!=` via structural `Constant.equals` instead of IEEE-754 / Scala `==` | `Bug01` | Paired VLP/TLP template (`F1`) | **Yes** (`80` `K1`/`K2` hits; `VLP_0002`) | High (Silent type-level mis-reduction) | Yes (0 warnings) |
| `RC2_TpdIsInstanceSingleton` | `dotty.tools.dotc.ast.tpd.isInstance` lowers non-`Object`-bounded and primitive `SingletonType` tests to `singleton(tp).equal(tree)` without class guard or bitwise float check | `Bug02`, `Bug03`, `Bug04`, `Bug05` | Direct singleton / match-type harness (`F2`) | **`Bug03`, `Bug04`, `Bug05`: Yes** (`158` `K5` `ClassCastException` hits + `336` `K1`/`K2` hits; `VLP_0051`, `VLP_0096`); **`Bug02`: No** (requires generic/`opaque` feature harness) | Critical (Soundness holes: `ClassCastException`, opaque breach, silent sign flip) | Yes (0 warnings) |
| `RC3_NullSingletonDisjointness` | SIP-56 match-type disjointness deems unrelated final-class singletons disjoint despite `Null` inhabiting both under default Scala 3, while `tpd.isInstance` emits `x eq a` without a non-null guard | `Bug06` | Direct SIP-56 / `Null` harness (`F3`) | **No** (requires `null` reference-singleton feature harness) | Critical (Soundness hole: `ClassCastException`) | Yes (0 warnings; blocked by `-Yexplicit-nulls`) |
| `RC4_InlinerConstantMatch` | `Inliner` evaluates constant patterns in `inline match` via type-level `Constant.equals` instead of runtime `==` semantics | `Bug07` | Paired VLP/`inline match` template (`F4`) | **Yes** (`157` `K4` hits; `VLP_0051`, `VLP_0096`, plus `CNaN` vs. `0.0/0.0` sub-finding on `VLP_0054`) | High (Semantic divergence between `inline match` and `match`) | Yes (0 warnings) |
| `RC5_NamedTupleValidation` | `NamedTuple[N, V](v)` accepts duplicate field names and mismatched name/value arities; field selection scans left-to-right while pattern destructuring resolves last-write-wins | `Bug08` | Direct `NamedTuple` harness (`F5`) | **No** (requires `NamedTuple` feature harness) | Medium–High (Spec violation & select-vs-pattern conflict) | Yes (0 warnings) |

---

## 5. Detailed Bug Catalog and Compiler Forensics

### Bug 01 (`RC1_OpsAnyNaN`): `scala.compiletime.ops.any.==` and `!=` Mis-Reduce `Double` and `Float` `NaN`

- **Reproducer:** `reproducers/Bug01_OpsAnyNaN.scala`
- **Severity:** High (silent compile-time mis-reduction + internal metamorphic inconsistency)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)
- **Issue-tracker status:** No fixed or matching `scala/scala3` issue found specifically covering `ops.any.==`/`!=` on `NaN`.

#### Minimal Code

```scala
import scala.compiletime.ops.any.{== as AEq, != as ANe}
import scala.compiletime.ops.double as D
import scala.compiletime.ops.float as F

type NaND = D./[0.0, 0.0]
type NaNF = F./[0.0f, 0.0f]

// All four proofs are accepted by scalac 3.10.1 under -Wall -Werror:
val proveEqD: AEq[NaND, NaND] =:= true  = summon[AEq[NaND, NaND] =:= true]
val proveNeD: ANe[NaND, NaND] =:= false = summon[ANe[NaND, NaND] =:= false]
val proveEqF: AEq[NaNF, NaNF] =:= true  = summon[AEq[NaNF, NaNF] =:= true]
val proveNeF: ANe[NaNF, NaNF] =:= false = summon[ANe[NaNF, NaNF] =:= false]
```

#### Verified Output (`Scala 3.10.1`)

```text
Double NaN == NaN: ops.any=true | finalVal=false | inlineIf=false | JVM=false
Double NaN != NaN: ops.any=false | JVM=true
Float  NaN == NaN: ops.any=true | JVM=false
Float  NaN != NaN: ops.any=false | JVM=true
```

#### Root Cause

Even within `scalac 3.10.1` itself, `final val` constant folding (`constValue[foldEqD.type]`), `inline if` constant folding (`inline if (0.0/0.0) == (0.0/0.0)`), and live JVM execution all agree that `NaN == NaN` is `false` and `NaN != NaN` is `true`. Only `scala.compiletime.ops.any.==` / `!=` reduces via structural `Constant.equals` on identical `Double`/`Float` `ConstantType(NaN)` values (including across distinct NaN-producing expressions such as `0.0 / 0.0` vs. `(1.0 / 0.0) - (1.0 / 0.0)` in `F1_OpsDifferential`, where `A.==[NaND1, NaND2]` also reduces to `true`). Notably, `A.==[NaND, NaNF]` reduces to `false`, confirming structural tag-and-value comparison rather than IEEE-754 semantics.

---

### Compiler Forensics for `RC2_TpdIsInstanceSingleton` (`Bug02`–`Bug05`)

Bugs 02–05 all trace to `dotty.tools.dotc.ast.tpd.isInstance` in the Scala 3 compiler, which lowers singleton type tests (`tree.isInstanceOf[tp]` and typed patterns `case _: tp`) as:

```scala
def isInstance(tp: Type)(using Context): Tree = tp.dealias match {
  case ConstantType(c) if c.tag == StringTag =>
    singleton(tp).equal(tree)
  case tp: SingletonType =>
    if tp.widen.derivesFrom(defn.ObjectClass) then
      tree.ensureConforms(defn.ObjectType).select(defn.Object_eq).appliedTo(singleton(tp))
    else
      singleton(tp).equal(tree)
  case _ =>
    tree.select(defn.Any_isInstanceOf)
}
```

Inspecting `-Vprint:patternMatcher,erasure` on `case _: 1 => "int-1"` confirms the generated code:

```scala
if Int.box(1) == x1 then
  {
    case val x2: Int = Int.unbox(x1: Object)
    return[matchResult1] "int-1"
  }
```

Because `tp.widen.derivesFrom(defn.ObjectClass)` is `false` for (i) unbounded generic type parameters `T`, (ii) unbounded `opaque type`s, and (iii) primitive `AnyVal` constant types, all four manifestations below bypass runtime class guards and/or IEEE-754 bitwise semantics without emitting `[E092]` unchecked-pattern warnings. This root cause relates to long-standing `scala/scala3#9359` (*"Unsound implementation of singleton type matching"*), which remains unfixed in Scala 3.10.1.

---

### Bug 02 (`RC2`): Unsound Generic and `opaque type` Singleton Coercion (`ClassCastException`)

- **Reproducer:** `reproducers/Bug02_GenericOpaqueSingletonSoundness.scala`
- **Severity:** Critical (complete non-numeric type-system soundness hole + `opaque type` encapsulation breach)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)

#### Minimal Code

```scala
object Bug02_Vault:
  opaque type SecretList = List[Int]
  val key: SecretList = List(1, 2, 3)
  def consZero(s: SecretList): List[Int] = 0 :: s

def coerce[T](witness: T, candidate: Any): T = candidate match
  case matched: witness.type => matched
  case _                     => sys.error("no match")

def forgeOpaque(candidate: Any): Bug02_Vault.SecretList = candidate match
  case matched: Bug02_Vault.key.type => matched
  case _                             => sys.error("no match")

// Mode "generic": coerces Vector(1, 2, 3) to List[Int] with 0 warnings, 0 casts
val xs: List[Int] = coerce[List[Int]](List(1, 2, 3), Vector(1, 2, 3))
println(0 :: xs)

// Mode "opaque": forges Bug02_Vault.SecretList from Vector outside Bug02_Vault
val forged: Bug02_Vault.SecretList = forgeOpaque(Vector(1, 2, 3))
println(Bug02_Vault.consZero(forged))
```

#### Verified Runtime Crashes (`Scala 3.10.1`)

```text
mode=generic exit=1:
  Exception in thread "main" java.lang.ClassCastException:
    class scala.collection.immutable.Vector1 cannot be cast to class scala.collection.immutable.List
    at Bug02_GenericOpaqueSingletonSoundness$.main(Bug02_GenericOpaqueSingletonSoundness.scala:29)

mode=opaque exit=1:
  Exception in thread "main" java.lang.ClassCastException:
    class scala.collection.immutable.Vector1 cannot be cast to class scala.collection.immutable.List
    at Bug02_GenericOpaqueSingletonSoundness$.forgeOpaque(Bug02_GenericOpaqueSingletonSoundness.scala:20)
```

In `F2_SingletonTypeTest`, the fuzzer also triggered the same soundness hole across `List`/`Range` (`$colon$colon` coerced as `Inclusive`), `Vector`/`List`, and custom `equals` classes (arbitrary `B` coerced into arbitrary `A`).

---

### Bug 03 (`RC2`): Cross-Numeric Literal Singleton Pattern Crash and `isInstanceOf` Contract Violation

- **Reproducer:** `reproducers/Bug03_CrossNumericSingletonCrash.scala`
- **Severity:** Critical (3-line pure pattern match crashes with `ClassCastException`; breaks `isInstanceOf[lit]` and dependent match types)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)

#### Minimal Code

```scala
type Cross[X] = X match
  case 1   => String
  case 1L  => Int
  case 'A' => Boolean

def classify(x: Any): String = x match
  case _: 1 => "int-1"
  case _    => "other"

def depClassify[X](x: X): Cross[X] = x match
  case _: 1   => "one-int"
  case _: 1L  => 42
  case _: 'A' => true
```

#### Verified Outputs and Crashes (`Scala 3.10.1`)

```text
mode=isInstanceOf exit=0:
  (1L: Any).isInstanceOf[1]   = true
  (1.0: Any).isInstanceOf[1]  = true
  (65: Any).isInstanceOf['A'] = true
  (BigInt(1): Any).isInstanceOf[1] = true

mode=pattern (classify(1L)) exit=1:
  Exception in thread "main" java.lang.ClassCastException:
    class java.lang.Long cannot be cast to class java.lang.Integer
    at scala.runtime.BoxesRunTime.unboxToInt(BoxesRunTime.java:100)
    at Bug03_CrossNumericSingletonCrash$.classify(Bug03_CrossNumericSingletonCrash.scala:17)

mode=matchtype (depClassify[1L](1L)) exit=1:
  Exception in thread "main" java.lang.ClassCastException:
    class java.lang.Long cannot be cast to class java.lang.Integer
    at scala.runtime.BoxesRunTime.unboxToInt(BoxesRunTime.java:100)
    at Bug03_CrossNumericSingletonCrash$.depClassify(Bug03_CrossNumericSingletonCrash.scala:21)
```

In `F2_SingletonTypeTest`, `case _: 1` crashed identically on `Byte`, `Short`, `Long`, `Float`, `Double`, `BigInt`, `BigDecimal`, and custom `ScalaNumber` subclasses; symmetric crashes occur for `case _: 1L`, `case _: 1.0`, `case _: 1.0f`, and `case _: 'A'`.

---

### Bug 04 (`RC2`): Signed-Zero (`-0.0` / `0.0`) Match-Type Soundness Hole and Silent Sign-Bit Flip

- **Reproducer:** `reproducers/Bug04_SignedZeroMatchTypeSoundness.scala`
- **Severity:** Critical (zero-warning `ClassCastException` + silent runtime value corruption `+0.0` → `-0.0`)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)

#### Minimal Code

```scala
type IsNegZero[X <: Double] = X match
  case -0.0 => Int
  case 0.0  => String

def classify[X <: Double](x: X): IsNegZero[X] = x match
  case _: -0.0 => 42
  case _: 0.0  => "zero"

// Mode "soundness": compiles with 0 warnings -> ClassCastException
val zero: 0.0 = 0.0
val res: String = classify[0.0](zero)

// Mode "signflip": even without match types, matching +0.0 against `case x: -0.0`
// silently flips its sign bit via constant propagation!
val z: Double = 0.0
val before = 1.0 / z // +Infinity
val after = z match
  case x: -0.0 => 1.0 / x // -Infinity!
  case _       => Double.NaN
```

#### Verified Outputs and Crash (`Scala 3.10.1`)

```text
mode=soundness exit=1:
  Exception in thread "main" java.lang.ClassCastException:
    class java.lang.Integer cannot be cast to class java.lang.String
    at Bug04_SignedZeroMatchTypeSoundness$.main(Bug04_SignedZeroMatchTypeSoundness.scala:26)

mode=signflip exit=0:
  1.0 / z = Infinity, after matching `case x: -0.0`: 1.0 / x = -Infinity
```

Identical behavior was verified for `Float` (`-0.0f` / `0.0f`) in `F2_SingletonTypeTest`. Match-type disjointness treats `-0.0` and `0.0` as disjoint (bit-exact `Constant.equals`), whereas runtime `case _: -0.0` executes `-0.0 == x`, which is `true` for `+0.0`.

---

### Bug 05 (`RC2`): `NaN` Singleton Match-Type Soundness Hole and Non-Reflexive `isInstanceOf[NaND]`

- **Reproducer:** `reproducers/Bug05_NaNMatchTypeSoundness.scala`
- **Severity:** Critical (zero-warning `ClassCastException` + non-reflexive `isInstanceOf` on own static type)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)

#### Minimal Code

```scala
import scala.compiletime.ops.double as D

type NaND = D./[0.0, 0.0]

type MatchNaN[X <: Double] = X match
  case NaND => Int
  case _    => String

def classify[X <: Double](x: X): MatchNaN[X] = x match
  case _: NaND => 42
  case _       => "not-nan"

val n: NaND = scala.compiletime.constValue[NaND]
// Mode "reflexivity": n.isInstanceOf[NaND] == false
// Mode "soundness":   val res: Int = classify[NaND](n) -> ClassCastException
```

#### Verified Outputs and Crash (`Scala 3.10.1`)

```text
mode=reflexivity exit=0:
  constValue[NaND].isInstanceOf[NaND] = false

mode=soundness exit=1:
  Exception in thread "main" java.lang.ClassCastException:
    class java.lang.String cannot be cast to class java.lang.Integer
    at scala.runtime.BoxesRunTime.unboxToInt(BoxesRunTime.java:100)
    at Bug05_NaNMatchTypeSoundness$.main(Bug05_NaNMatchTypeSoundness.scala:33)
```

Identical behavior was verified for `Float` (`0.0f / 0.0f`) in `F2_SingletonTypeTest`. Compile-time match-type reduction accepts `NaND` as matching `case NaND => Int`, while runtime `case _: NaND` compiles to `Double.NaN == x` (always `false`), falling through to `case _ => "not-nan"`.

---

### Bug 06 (`RC3_NullSingletonDisjointness`): `null`-Valued Reference Singletons Violate SIP-56 Match-Type Disjointness

- **Reproducer:** `reproducers/Bug06_NullSingletonMatchTypeSoundness.scala`
- **Severity:** Critical (non-numeric, zero-warning `ClassCastException` under default Scala 3)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)
- **`scalac -Yexplicit-nulls`:** Rejected at compile time (`val a: String = null` is illegal when explicit nulls are enabled).

#### Minimal Code

```scala
val a: String  = null
val b: Integer = null

type Which[X] = X match
  case a.type => Int
  case b.type => String

def classify[X](x: X): Which[X] = x match
  case _: a.type => 42
  case _: b.type => "is-b"

val s: String = classify[b.type](b)
println(s.length)
```

#### Verified Runtime Crash (`Scala 3.10.1`)

```text
exit=1:
  Exception in thread "main" java.lang.ClassCastException:
    class java.lang.Integer cannot be cast to class java.lang.String
    at Bug06_NullSingletonMatchTypeSoundness$.main(Bug06_NullSingletonMatchTypeSoundness.scala:25)
```

#### Root Cause

Under default Scala 3 (where `Null <: AnyRef`), `null` inhabits both `String` and `Integer`. Nevertheless, SIP-56 provable disjointness deems `a.type` (`<: String`) and `b.type` (`<: Integer`) disjoint because `String` and `Integer` are unrelated final classes, reducing `Which[b.type]` to `String`. At runtime, `tpd.isInstance` lowers `case _: a.type` to `x eq a` without a `x != null` guard; since `null eq null` is `true`, `classify[b.type](b)` returns `42: Int` where `String` is expected.

---

### Bug 07 (`RC4_InlinerConstantMatch`): `inline match` Diverges from Runtime `match` on Constant Literals

- **Reproducer:** `reproducers/Bug07_InlineMatchConstantDivergence.scala`
- **Severity:** High (semantic divergence and differing runtime return types between `inline match` / `transparent inline` and runtime `match`)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)

#### Minimal Code

```scala
final val NaNVal = 0.0 / 0.0

inline def inlineZero(inline x: Double): Int = inline x match
  case -0.0 => 1
  case 0.0  => 2
  case _    => 3

inline def inlineNaN(inline x: Double): Int = inline x match
  case NaNVal => 1
  case _      => 2

transparent inline def inlineCross(inline x: Any): Any = inline x match
  case 1   => "int-1"
  case 1L  => 100
  case 'A' => true
  case 65  => 3.14
  case _   => ()
```

#### Verified Output vs. Identical Runtime `match` (`Scala 3.10.1`)

```text
Zero(0.0):     inline=2 vs runtime=1
NaN(0.0/0.0):  inline=1 vs runtime=2
Cross(1L):     inline=100 (int) vs runtime=int-1 (String)
Cross(65):     inline=3.14 (double) vs runtime=true (Boolean)
```

#### Root Cause

During inlining, constant patterns in `inline match` are matched by type-level `ConstantType` identity (`Constant.equals`, which distinguishes `-0.0` from `0.0`, treats `NaN` as equal to `NaN`, and distinguishes `1` from `1L` and `'A'` from `65`) instead of Scala runtime `==` semantics. Adding `inline` to a pure pattern match on constants therefore silently alters both control flow and—for `transparent inline`—the returned type and value.

---

### Bug 08 (`RC5_NamedTupleValidation`): `NamedTuple` Accepts Duplicate Field Names (`select != pattern`) and Mismatched Arities

- **Reproducer:** `reproducers/Bug08_NamedTupleDuplicateAndArity.scala`
- **Severity:** Medium–High (specification violation and internal selector-vs-destructuring conflict in a Scala 3.7–3.10 language feature)
- **`scalac -Wall -Werror`:** Exit code `0` (0 warnings)

#### Minimal Code

```scala
import scala.NamedTuple.*

type Dup      = NamedTuple[("a", "a"), (Int, String)]
type Mismatch = NamedTuple[("a", "b", "c"), (Int, String)]

val d: Dup = NamedTuple[("a", "a"), (Int, String)]((42, "hello"))
val bySelect: Int = d.a            // 42 (Int) — first "a"
val (a = byPattern) = d            // "hello" (String) — second "a"!
val byMatch: String = d match
  case (a = s) => s                // "hello" (String) — second "a"!

val m: Mismatch = NamedTuple[("a", "b", "c"), (Int, String)]((42, "hello"))
val r = m.reverse                  // r.c == "hello", r.b == 42, r.a vanishes!
```

#### Verified Output (`Scala 3.10.1`)

```text
Duplicate field `a`: d.a=42 (int) vs pattern=hello (String) vs match=hello (String)
Mismatched arity reverse: orig=(a=42, b=hello) -> rev=(c=hello, b=42)
```

#### Root Cause

Although Scala 3's `NamedTuple` specification forbids duplicate element names (and rejects `(a = 1, a = "hello")` literal syntax and non-string name tuples via `"Malformed NamedTuple: names must be string types"`), constructing values via `NamedTuple[N, V](v)` checks neither label uniqueness nor `Tuple.Size[N] == Tuple.Size[V]`. Consequently, on the same duplicate-field value `d`, member selection scans left-to-right (resolving index 0: `42: Int`), whereas named-tuple destructuring and pattern matching build a name-to-index map where the later entry overwrites the earlier one (resolving index 1: `"hello": String`). For mismatched arities, `Tuple.Reverse` reverses names and values independently, shifting labels onto unrelated runtime positions.

---

## 6. Investigated Non-Bugs and Scientific Controls

To maintain strict precision and avoid false positives, several initially suspicious observations were cross-checked against live JVM execution and the Scala 3 specification and explicitly **excluded** from the bug count:

1. **Cross-numeric precision loss in `ops.any.==` (e.g., `9007199254740993L == 9007199254740992.0`, `2147483647 == 2147483648.0f`):** Both `scalac` and live JVM `scala 3.10.1` return `true` per SLS §12.2 (`BoxesRunTime.equalsNumNum` widening). Not a bug.
2. **`scala.compiletime.ops.int.S[Int.MaxValue]` and `ops.long.S[Long.MaxValue]` remaining unreduced:** Intentional Peano overflow guard on `S`. Not a bug.
3. **Out-of-bounds `string.Substring` / `string.CharAt` and invalid regex in `string.Matches`:** `scalac 3.10.1` emits clean compile-time type errors rather than crashing. Not a bug.
4. **Static-type dispatch in `inline match` on non-constant supertypes (`val b: Base = new Sub; inline b match { case _: Sub => ... }`):** Matches the static type of the scrutinee per the Scala 3 `inline match` specification. Excluded; only constant-literal `inline match` divergence (`Bug07`) is reported.
5. **Baseline sanity checks that passed with 0 discrepancies:** All 31 `final val` constant-folding edge cases, all 70 non-NaN `compiletime.ops` edge cases (including `Int.MinValue / -1`, `Long` shifts by `64`/`-1`, `Double`/`Float` `%` and `ToInt`/`ToLong` saturation), all 400 `K1`/`K2`/`K3`/`K4` integer affine/factorial boundary checks, all 350 `Tuple`/`TupleXXL` checks, and all 150 `F6_GadtAndPolyStress` checks passed cleanly.

---

## 7. Reproducing All Experiments and Bugs

### Run the Full 2,506-Check Fuzzer + All 8 `-Wall -Werror` Reproducers

```bash
cd rd1_fuzzer
python3 run_rd1_fuzzer.py --seed 42
```

(If `scalac`/`scala` are not on `PATH`, set `SCALAC=/path/to/scalac SCALA=/path/to/scala`.)

### Run Any Standalone Reproducer Manually

```bash
# Example: Bug02 (generic and opaque soundness holes)
mkdir -p /tmp/rd1_out
scalac -Wall -Werror -d /tmp/rd1_out rd1_fuzzer/reproducers/Bug02_GenericOpaqueSingletonSoundness.scala
scala -cp /tmp/rd1_out -M Bug02_GenericOpaqueSingletonSoundness -- generic
scala -cp /tmp/rd1_out -M Bug02_GenericOpaqueSingletonSoundness -- opaque

# Example: Bug04 (signed-zero soundness hole and +0.0 -> -0.0 sign flip)
scalac -Wall -Werror -d /tmp/rd1_out rd1_fuzzer/reproducers/Bug04_SignedZeroMatchTypeSoundness.scala
scala -cp /tmp/rd1_out -M Bug04_SignedZeroMatchTypeSoundness -- soundness
scala -cp /tmp/rd1_out -M Bug04_SignedZeroMatchTypeSoundness -- signflip
```

### Artifact Index

- `rd1_fuzzer/EXPERIMENTS_AND_BUGS.md` — This full technical report.
- `rd1_fuzzer/README.md` — Quick-start summary.
- `rd1_fuzzer/run_rd1_fuzzer.py` — Deterministic 6-family template/harness fuzzer and reproducer verifier.
- `rd1_fuzzer/reproducers/Bug01_*.scala` … `Bug08_*.scala` — 8 minimal standalone `-Wall -Werror` reproducers.
- `rd1_fuzzer/results/rd1_fuzzer_report.json` — Complete structured JSON log of all 2,506 checks, sample bug hits, and reproducer exit codes/traces.
- `rd1_fuzzer/results/rd1_family_summary.csv` — Per-family check counts, discrepancy counts, triggered bugs, and runtimes.
- `rd1_fuzzer/e2e_translator/` — Air-gapped end-to-end VLP-source-to-TLP translator (`vlp_ast.py`, `vlp_generator.py`, `tlp_translator.py`, `run_e2e_fuzzer.py`), 200 standalone generated VLPs (`generated/vlp/`), 200 automatically translated TLPs (`generated/tlp/`), and full results (`results/e2e_report.json`, `results/e2e_discrepancies.csv`).

---

## 8. End-to-End Automated VLP-to-TLP Translation Study (`e2e_translator/`)

To test whether compiler bugs can be discovered **strictly through automated VLP→TLP translation** without hand-crafted paired templates, we implemented an air-gapped source-to-source pipeline in `rd1_fuzzer/e2e_translator/`:

1. **Pure VLP Generation (`vlp_generator.py`):** Emits **200 standalone, runnable Scala 3 VLP files** (`generated/vlp/VLP_0001.scala`–`VLP_0200.scala`) across five categories (`arith_cmp`, `match_float`, `match_cross_numeric`, `match_int_str_bool`, `nested_expr_stress`). Generated VLPs contain zero `scala.compiletime`, match-type, `inline`, or singleton-type constructs.
2. **Air-Gapped Parsing (`vlp_ast.py`):** Reads each `.scala` VLP file back from disk using a recursive-descent Scala 3 VLP parser (`parse_vlp_scala`) before any translation runs.
3. **General Automated Translation (`tlp_translator.py`):** Mechanically lowers every parsed VLP AST—with zero bug-specific rules and zero `asInstanceOf` casts—into `generated/tlp/TLP_VLP_XXXX.scala` across four compiler boundaries:
   - **`K1`:** Closed match types + `scala.compiletime.ops.{int,long,float,double,string,boolean,any}` evaluated via `constValue`;
   - **`K2`:** Higher-kinded type lambda (`[P_x <: T] =>> ComputeK1[P_x]`) applied through `ApplyK2`;
   - **`K4`:** `transparent inline def` lowering (`inline val`, `inline if`, `inline match`);
   - **`K5`:** For all 130 parameter-matching VLPs, a dependent match-type witness (`type MatchK5[X <: T] <: BranchRes`) with branch-provenance case classes (`Br0`..`BrK`) and typed singleton patterns (`case _: <lit>`).
4. **Live JVM Oracle (`run_e2e_fuzzer.py`):** Executes all 200 untouched VLPs on the JVM (`800` oracle evaluations), compiles and executes all 200 auto-translated TLPs under `scalac 3.10.1` (`2,920` checks), and verifies representative translated witness files under `scalac -Wall -Werror`.

### 8.1 Measured End-to-End Results (`Scala 3.10.1`, `--count 200 --seed 42`)

| VLP Category | Standalone VLPs | Translated TLP Checks | Discrepancies | Notes |
|---|---:|---:|---:|---|
| `arith_cmp` | 50 | 600 | 60 | `Bug01` (`ops.any.==`/`!=` on `Double`/`Float` `NaN`) |
| `match_float` | 45 | 720 | 261 | `Bug04` (signed zero), `Bug05` (`NaN`), `Bug07` (`inline match`) |
| `match_cross_numeric` | 45 | 720 | 360 | `Bug03` (cross-numeric `K1`/`K2` + `K5` `ClassCastException`), `Bug07` (`inline match`) |
| `match_int_str_bool` | 40 | 640 | 0 | Control suite: 100% agreement across `K1`, `K2`, `K4`, `K5`, and JVM |
| `nested_expr_stress` | 20 | 240 | 50 | `Bug01` (inside `val`/`if`) + `Bug04`/`Bug07` (nested `match`) |
| **Total** | **200** | **2,920** | **731** | **Total time: 30.28 s** (`10.20 s` VLP JVM + `20.08 s` TLP) |

| Boundary | Checks | Discrepancies | Highlights |
|---|---:|---:|---|
| `K1` (Closed Match Type + `ops`) | 800 | 208 | Catches `Bug01`, plus match-type divergence vs. JVM `match` on `-0.0`, `NaN`, and cross-numeric literals |
| `K2` (HKT Type Lambda) | 800 | 208 | `K1 != K2: 0` (consistent with `K1`) |
| `K4` (`inline def` / `inline match`) | 800 | 157 | Catches `Bug07`; **`51` internal `K1 != K4` metamorphic splits** (e.g., `K1` says `NaN == NaN` is `true` while `K4` says `false`) |
| `K5` (Dependent Match-Type Witness) | 520 | 158 | **158 zero-warning, zero-cast `ClassCastException` crashes** (`90` cross-numeric, `34` signed-zero, `34` `NaN`) |

### 8.2 Representative Auto-Translated Witness Pairs (All 10/10 `-Wall -Werror` Clean)

| Witness Class | Hits | Witness VLP | `-Wall -Werror` | Auto-Translated TLP Output vs. Untouched VLP (JVM) |
|---|---:|---|---|---|
| `Bug01_K1K2_OpsAny_NaN_MisReduction` | 80 | `VLP_0002` (call 0) | `rc=0` | `TLP(K1)=true(Boolean)` vs. `VLP(JVM)=false(Boolean)` |
| `Bug03_K1K2_CrossNumeric_MatchType_Divergence` | 180 | `VLP_0096` (call 1) | `rc=0` | `TLP(K1)=26(Integer)` vs. `VLP(JVM)=10(Integer)` |
| `Bug03_K5_CrossNumeric_Singleton_CCE` | 90 | `VLP_0096` (call 1) | `rc=0` | `ClassCastException: java.lang.Long cannot be cast to class java.lang.Integer` |
| `Bug04_K1K2_SignedZero_MatchType_Divergence` | 88 | `VLP_0051` (call 1) | `rc=0` | `TLP(K1)=53(Integer)` vs. `VLP(JVM)=30(Integer)` |
| `Bug04_K5_SignedZero_MatchType_CCE` | 34 | `VLP_0051` (call 1) | `rc=0` | `ClassCastException: TLP_VLP_0051$Br1 cannot be cast to class TLP_VLP_0051$Br2` |
| `Bug05_K1K2_NaN_MatchType_Divergence` | 68 | `VLP_0051` (call 0) | `rc=0` | `TLP(K1)=19(Integer)` vs. `VLP(JVM)=53(Integer)` |
| `Bug05_K5_NaN_MatchType_CCE` | 34 | `VLP_0051` (call 0) | `rc=0` | `ClassCastException: TLP_VLP_0051$Br2 cannot be cast to class TLP_VLP_0051$Br0` |
| `Bug07_K4_InlineMatch_CrossNumeric_Divergence` | 90 | `VLP_0096` (call 1) | `rc=0` | `TLP(K4)=26(Integer)` vs. `VLP(JVM)=10(Integer)` |
| `Bug07_K4_InlineMatch_NaN_Divergence` | 23 | `VLP_0051` (call 0) | `rc=0` | `TLP(K4)=19(Integer)` vs. `VLP(JVM)=53(Integer)` |
| `Bug07_K4_InlineMatch_SignedZero_Divergence` | 44 | `VLP_0051` (call 1) | `rc=0` | `TLP(K4)=53(Integer)` vs. `VLP(JVM)=30(Integer)` |

#### Example Auto-Translated Pair (`VLP_0002.scala` → `TLP_VLP_0002.scala`)

Untouched generated VLP (`generated/vlp/VLP_0002.scala`):
```scala
def compute(a: Float, b: Float): Boolean = {
  val t0: Float = (a / b)
  val t1: Float = (a / b)
  (t0 == t1)
}
// Live JVM on compute(0.0f, 0.0f): false
```

Mechanically translated TLP (`generated/tlp/TLP_VLP_0002.scala`, `-Wall -Werror` clean):
```scala
type ComputeK1[P_a <: Float, P_b <: Float] =
  scala.compiletime.ops.any.`==`[
    scala.compiletime.ops.float.`/`[P_a, P_b],
    scala.compiletime.ops.float.`/`[P_a, P_b]
  ]
// constValue[ComputeK1[0.0f, 0.0f]]: true  (while K4 computeK4(0.0f, 0.0f) returns false!)
```

### 8.3 Additional Sub-Finding Surfaced by Automated Translation (`VLP_0054`)

Automated end-to-end translation also exposed a referential-transparency anomaly inside `Bug07` (`RC4_InlinerConstantMatch`) on `VLP_0054.scala`: when `final val CNaN: Double = (0.0 / 0.0)` carries an explicit `: Double` type annotation, `inline x match { case CNaN => 15; case 0.0 => 35; case _ => 47 }` evaluates **`computeK4(CNaN)` to `15`** (matching `case CNaN`) while evaluating **`computeK4((0.0 / 0.0))` to `47`** (falling through to `case _`), whereas runtime `match` returns `47` for both calls.

### 8.4 Reproducing the End-to-End Translator Study

```bash
cd rd1_fuzzer/e2e_translator
python3 run_e2e_fuzzer.py --count 200 --seed 42
```
