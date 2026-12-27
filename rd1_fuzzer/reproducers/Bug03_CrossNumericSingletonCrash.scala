/** Bug 03: Runtime ClassCastException and isInstanceOf contract violation
  * for literal singleton type patterns (`case _: 1`, `case _: 1L`, `case _: 'A'`, etc.).
  *
  * Root cause: patternMatcher/tpd.isInstance compiles `case _: 1` to
  * `if Int.box(1) == x1 then { val x2: Int = Int.unbox(x1); ... }`,
  * omitting `x1.isInstanceOf[Int]` before calling cooperative numeric `==` and unboxing.
  * Compiles cleanly under -Wall -Werror; crashes on Byte, Short, Long, Float, Double,
  * BigInt, BigDecimal, and in dependent match types.
  */
object Bug03_CrossNumericSingletonCrash:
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

  def main(args: Array[String]): Unit =
    val mode = if args.nonEmpty then args(0) else "pattern"
    mode match
      case "isInstanceOf" =>
        // Violates x.isInstanceOf[T] ==> x.asInstanceOf[T] safety:
        println(s"(1L: Any).isInstanceOf[1]   = ${(1L: Any).isInstanceOf[1]}")
        println(s"(1.0: Any).isInstanceOf[1]  = ${(1.0: Any).isInstanceOf[1]}")
        println(s"(65: Any).isInstanceOf['A'] = ${(65: Any).isInstanceOf['A']}")
        println(s"(BigInt(1): Any).isInstanceOf[1] = ${(BigInt(1): Any).isInstanceOf[1]}")
      case "pattern" =>
        // Crashes with ClassCastException: java.lang.Long cannot be cast to java.lang.Integer
        println(classify(1L))
      case "matchtype" =>
        // Dependent match type with 0 warnings; crashes on valid call f[1L](1L)
        val n: Int = depClassify[1L](1L)
        println(n)
      case _ =>
        sys.error(s"unknown mode: $mode")
