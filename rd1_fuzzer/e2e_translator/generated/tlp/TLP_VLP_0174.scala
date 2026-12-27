// Automatically translated from VLP_0174.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0174:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type MatchH_0[S, P_x <: Int] = S match
    case 10 => scala.compiletime.ops.int.`+`[P_x, 10]
    case 0 => scala.compiletime.ops.int.`*`[P_x, 2]
    case -5 => 99
    case _ => scala.compiletime.ops.int.`-`[P_x, 1]
  type ComputeK1[P_x <: Int] = MatchH_0[P_x, P_x]
  type ApplyK2[F[_ <: Int], X <: Int] = F[X]

  transparent inline def computeK4(inline x: Int): Any = {
    (inline x match {
      case 10 => (x + 10)
      case 0 => (x * 2)
      case -5 => 99
      case _ => (x - 1)
    })
  }

  sealed trait BranchRes { def v: Int }
  final case class Br0(v: Int) extends BranchRes
  final case class Br1(v: Int) extends BranchRes
  final case class Br2(v: Int) extends BranchRes
  final case class Br3(v: Int) extends BranchRes
  type MatchK5[X <: Int] <: BranchRes = X match
    case 10 => Br0
    case 0 => Br1
    case -5 => Br2
    case _ => Br3
  def computeK5[X <: Int](x: X): MatchK5[X] = x match
    case _: 10 => Br0((x + 10))
    case _: 0 => Br1((x * 2))
    case _: -5 => Br2(99)
    case _ => Br3((x - 1))

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0174|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[10]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Int] =>> ComputeK1[P_x], 10]]))
    emit("K4", 0, showVal(computeK4(10)))
    try { val res: MatchK5[10] = computeK5[10](scala.compiletime.constValue[10]); emit("K5", 0, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 0, e.getMessage) }
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[0]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Int] =>> ComputeK1[P_x], 0]]))
    emit("K4", 1, showVal(computeK4(0)))
    try { val res: MatchK5[0] = computeK5[0](scala.compiletime.constValue[0]); emit("K5", 1, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 1, e.getMessage) }
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[-5]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Int] =>> ComputeK1[P_x], -5]]))
    emit("K4", 2, showVal(computeK4(-5)))
    try { val res: MatchK5[-5] = computeK5[-5](scala.compiletime.constValue[-5]); emit("K5", 2, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 2, e.getMessage) }
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[42]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Int] =>> ComputeK1[P_x], 42]]))
    emit("K4", 3, showVal(computeK4(42)))
    try { val res: MatchK5[42] = computeK5[42](scala.compiletime.constValue[42]); emit("K5", 3, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 3, e.getMessage) }
  }

  def main(args: Array[String]): Unit = run()
