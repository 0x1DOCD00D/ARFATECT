/** Bug 04: Type-system unsoundness (ClassCastException) AND silent sign-bit
  * corruption (+0.0 -> -0.0) for signed-zero singleton types (-0.0 / 0.0, Double & Float).
  *
  * Root cause: Match-type disjointness treats `-0.0` and `0.0` as disjoint
  * (via bitwise Constant.equals), while runtime `tpd.isInstance` lowers
  * `case _: -0.0` to `-0.0 == x` (which is true for `+0.0`). Constant propagation
  * on `case x: -0.0` also replaces `+0.0` with `-0.0`, flipping `1.0 / x` from
  * `+Infinity` to `-Infinity`.
  */
object Bug04_SignedZeroMatchTypeSoundness:
  type IsNegZero[X <: Double] = X match
    case -0.0 => Int
    case 0.0  => String

  def classify[X <: Double](x: X): IsNegZero[X] = x match
    case _: -0.0 => 42
    case _: 0.0  => "zero"

  def main(args: Array[String]): Unit =
    val mode = if args.nonEmpty then args(0) else "soundness"
    mode match
      case "soundness" =>
        // Compiles cleanly under -Wall -Werror; crashes with ClassCastException:
        // java.lang.Integer cannot be cast to java.lang.String
        val zero: 0.0 = 0.0
        val res: String = classify[0.0](zero)
        println(res.length)
      case "signflip" =>
        // Even without match types, matching +0.0 against `case x: -0.0` silently
        // mutates the runtime value from +0.0 to -0.0!
        val z: Double = 0.0
        val before = 1.0 / z
        val after = z match
          case x: -0.0 => 1.0 / x
          case _       => Double.NaN
        println(s"1.0 / z = $before, after matching `case x: -0.0`: 1.0 / x = $after")
        assert(before == Double.PositiveInfinity && after == Double.NegativeInfinity)
      case _ =>
        sys.error(s"unknown mode: $mode")
