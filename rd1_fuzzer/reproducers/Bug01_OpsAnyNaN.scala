import scala.compiletime.ops.any.{== as AEq, != as ANe}
import scala.compiletime.ops.double as D
import scala.compiletime.ops.float as F

/** Bug 01: scala.compiletime.ops.any.== and != mis-reduce Double/Float NaN.
  *
  * Expected (IEEE-754, live JVM, and scalac's own `final val` / `inline if`):
  *   NaN == NaN is false; NaN != NaN is true.
  * Actual in scalac 3.10.1:
  *   ops.any.==[NaND, NaND] reduces to `true`; ops.any.!=[NaND, NaND] reduces to `false`
  *   (identically for Float NaNF).
  */
object Bug01_OpsAnyNaN:
  type NaND = D./[0.0, 0.0]
  type NaNF = F./[0.0f, 0.0f]

  // Type-level proofs accepted by scalac 3.10.1 with -Wall -Werror:
  val proveEqD: AEq[NaND, NaND] =:= true  = summon[AEq[NaND, NaND] =:= true]
  val proveNeD: ANe[NaND, NaND] =:= false = summon[ANe[NaND, NaND] =:= false]
  val proveEqF: AEq[NaNF, NaNF] =:= true  = summon[AEq[NaNF, NaNF] =:= true]
  val proveNeF: ANe[NaNF, NaNF] =:= false = summon[ANe[NaNF, NaNF] =:= false]

  // scalac's own final-val and inline-if constant folders disagree with ops.any:
  final val foldEqD = (0.0 / 0.0) == (0.0 / 0.0)
  inline def inlineIfEq(inline a: Double, inline b: Double): Boolean =
    inline if a == b then true else false

  def main(args: Array[String]): Unit =
    val tlpEqD: Boolean = scala.compiletime.constValue[AEq[NaND, NaND]]
    val tlpNeD: Boolean = scala.compiletime.constValue[ANe[NaND, NaND]]
    val tlpEqF: Boolean = scala.compiletime.constValue[AEq[NaNF, NaNF]]
    val tlpNeF: Boolean = scala.compiletime.constValue[ANe[NaNF, NaNF]]

    val d = 0.0 / 0.0
    val f = 0.0f / 0.0f
    val vlpEqD: Boolean = (d: Any) == (d: Any)
    val vlpNeD: Boolean = (d: Any) != (d: Any)
    val vlpEqF: Boolean = (f: Any) == (f: Any)
    val vlpNeF: Boolean = (f: Any) != (f: Any)

    val finalFold: Boolean = scala.compiletime.constValue[foldEqD.type]
    val inlineIf: Boolean  = inlineIfEq(0.0 / 0.0, 0.0 / 0.0)

    println(s"Double NaN == NaN: ops.any=$tlpEqD | finalVal=$finalFold | inlineIf=$inlineIf | JVM=$vlpEqD")
    println(s"Double NaN != NaN: ops.any=$tlpNeD | JVM=$vlpNeD")
    println(s"Float  NaN == NaN: ops.any=$tlpEqF | JVM=$vlpEqF")
    println(s"Float  NaN != NaN: ops.any=$tlpNeF | JVM=$vlpNeF")
    assert(tlpEqD != vlpEqD && tlpNeD != vlpNeD && tlpEqF != vlpEqF && tlpNeF != vlpNeF)
