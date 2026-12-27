/** Bug 07: Semantic divergence between `inline match` and runtime `match`
  * on constant literals (-0.0/0.0, NaN final val, and cross-numeric 1L/1.0/65).
  *
  * Root cause: The inliner reduces constant patterns in `inline match` using
  * type-level ConstantType identity (`Constant.equals`) rather than Scala
  * runtime `==` semantics, breaking semantic equivalence between `inline match`
  * and `match` (including `transparent inline` returning different runtime types).
  */
object Bug07_InlineMatchConstantDivergence:
  final val NaNVal = 0.0 / 0.0

  inline def inlineZero(inline x: Double): Int = inline x match
    case -0.0 => 1
    case 0.0  => 2
    case _    => 3

  def runtimeZero(x: Double): Int = x match
    case -0.0 => 1
    case 0.0  => 2
    case _    => 3

  inline def inlineNaN(inline x: Double): Int = inline x match
    case NaNVal => 1
    case _      => 2

  def runtimeNaN(x: Double): Int = x match
    case NaNVal => 1
    case _      => 2

  transparent inline def inlineCross(inline x: Any): Any = inline x match
    case 1   => "int-1"
    case 1L  => 100
    case 'A' => true
    case 65  => 3.14
    case _   => ()

  def runtimeCross(x: Any): Any = x match
    case 1   => "int-1"
    case 1L  => 100
    case 'A' => true
    case 65  => 3.14
    case _   => ()

  def main(args: Array[String]): Unit =
    val iz = inlineZero(0.0);    val rz = runtimeZero(0.0)
    val in = inlineNaN(NaNVal);  val rn = runtimeNaN(NaNVal)
    val il: Int = inlineCross(1L);       val rl = runtimeCross(1L)
    val ic: Double = inlineCross(65);    val rc = runtimeCross(65)

    println(s"Zero(0.0):     inline=$iz vs runtime=$rz")
    println(s"NaN(0.0/0.0):  inline=$in vs runtime=$rn")
    println(s"Cross(1L):     inline=$il (${il.getClass.getSimpleName}) vs runtime=${rl.toString} (${rl.getClass.getSimpleName})")
    println(s"Cross(65):     inline=$ic (${ic.getClass.getSimpleName}) vs runtime=${rc.toString} (${rc.getClass.getSimpleName})")
    assert(iz != rz && in != rn && il != rl && ic != rc)
