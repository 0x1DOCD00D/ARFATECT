import scala.compiletime.ops.double as D

/** Bug 05: Type-system unsoundness (ClassCastException) and non-reflexive
  * `isInstanceOf` for NaN singleton types (Double & Float).
  *
  * Root cause: Compile-time match-type reduction and `=:=` treat `NaND = 0.0 / 0.0`
  * as a matching singleton type (`MatchNaN[NaND] =:= Int`), while runtime
  * `tpd.isInstance` lowers `case _: NaND` to `Double.NaN == x` (always false).
  * Execution falls through to `case _` returning String where Int is required.
  */
object Bug05_NaNMatchTypeSoundness:
  type NaND = D./[0.0, 0.0]

  type MatchNaN[X <: Double] = X match
    case NaND => Int
    case _    => String

  def classify[X <: Double](x: X): MatchNaN[X] = x match
    case _: NaND => 42
    case _       => "not-nan"

  def main(args: Array[String]): Unit =
    val mode = if args.nonEmpty then args(0) else "soundness"
    val n: NaND = scala.compiletime.constValue[NaND]
    mode match
      case "reflexivity" =>
        // A non-null value of static type NaND fails `isInstanceOf[NaND]`:
        println(s"constValue[NaND].isInstanceOf[NaND] = ${n.isInstanceOf[NaND]}")
        assert(!n.isInstanceOf[NaND])
      case "soundness" =>
        // Compiles cleanly under -Wall -Werror; crashes with ClassCastException:
        // java.lang.String cannot be cast to java.lang.Integer
        val res: Int = classify[NaND](n)
        println(res)
      case _ =>
        sys.error(s"unknown mode: $mode")
