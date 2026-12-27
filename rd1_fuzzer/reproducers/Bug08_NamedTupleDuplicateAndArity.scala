import scala.NamedTuple.*

/** Bug 08: NamedTuple specification violations and semantic conflict in Scala 3.10.1.
  *
  * (a) Duplicate field names (`NamedTuple[("a", "a"), (Int, String)]`) are accepted
  *     with zero errors/warnings despite the spec forbidding duplicate names. On the
  *     same value `d`, field selection `d.a` returns `42: Int` (first occurrence),
  *     whereas pattern destructuring `val (a = x) = d` and `match` return `"hello": String`
  *     (second occurrence).
  * (b) Mismatched name/value tuple arities (`NamedTuple[("a", "b", "c"), (Int, String)]`)
  *     are accepted with zero errors/warnings, and `.reverse` silently shifts names onto
  *     the wrong runtime elements (`r.c` gets `"hello"`, `r.b` gets `42`, `r.a` disappears).
  */
object Bug08_NamedTupleDuplicateAndArity:
  type Dup      = NamedTuple[("a", "a"), (Int, String)]
  type Mismatch = NamedTuple[("a", "b", "c"), (Int, String)]

  def main(args: Array[String]): Unit =
    val d: Dup = NamedTuple[("a", "a"), (Int, String)]((42, "hello"))
    val bySelect: Int = d.a
    val (a = byPattern) = d
    val byMatch: String = d match
      case (a = s) => s
    println(s"Duplicate field `a`: d.a=$bySelect (${bySelect.getClass.getSimpleName}) " +
      s"vs pattern=$byPattern (${byPattern.getClass.getSimpleName}) " +
      s"vs match=$byMatch (${byMatch.getClass.getSimpleName})")
    assert(bySelect == 42 && byPattern == "hello" && byMatch == "hello")

    val m: Mismatch = NamedTuple[("a", "b", "c"), (Int, String)]((42, "hello"))
    val r = m.reverse
    println(s"Mismatched arity reverse: orig=(a=${m.a}, b=${m.b}) -> rev=(c=${r.c}, b=${r.b})")
    assert(m.a == 42 && m.b == "hello" && r.c == "hello" && r.b == 42)
