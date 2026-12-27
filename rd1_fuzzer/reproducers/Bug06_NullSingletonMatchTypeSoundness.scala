/** Bug 06: Type-system unsoundness (ClassCastException, 0 warnings, 0 casts)
  * for null-valued reference singleton types in match types (default Scala 3).
  *
  * Root cause: Match-type provable disjointness (SIP-56) deems `a.type` (<: String)
  * and `b.type` (<: Integer) disjoint because `String` and `Integer` are unrelated
  * final classes, ignoring that `null` inhabits both under default Scala 3.
  * Meanwhile `tpd.isInstance` compiles `case _: a.type` to `x eq a`, which evaluates
  * `null eq null == true`, returning Int where String is expected.
  */
object Bug06_NullSingletonMatchTypeSoundness:
  val a: String  = null
  val b: Integer = null

  type Which[X] = X match
    case a.type => Int
    case b.type => String

  def classify[X](x: X): Which[X] = x match
    case _: a.type => 42
    case _: b.type => "is-b"

  def main(args: Array[String]): Unit =
    // Compiles cleanly under -Wall -Werror; crashes with ClassCastException:
    // java.lang.Integer cannot be cast to java.lang.String
    val s: String = classify[b.type](b)
    println(s.length)
