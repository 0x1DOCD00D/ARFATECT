// Automatically translated from VLP_0137.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0137:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type MatchH_0[S, P_x <: Any] = S match
    case 0 => 14
    case -0.0 => 17
    case 0.0f => 37
    case "0" => 53
    case _ => 62
  type ComputeK1[P_x <: Any] = MatchH_0[P_x, P_x]
  type ApplyK2[F[_ <: Any], X <: Any] = F[X]

  transparent inline def computeK4(inline x: Any): Any = {
    (inline x match {
      case 0 => 14
      case -0.0 => 17
      case 0.0f => 37
      case "0" => 53
      case _ => 62
    })
  }

  sealed trait BranchRes { def v: Int }
  final case class Br0(v: Int) extends BranchRes
  final case class Br1(v: Int) extends BranchRes
  final case class Br2(v: Int) extends BranchRes
  final case class Br3(v: Int) extends BranchRes
  final case class Br4(v: Int) extends BranchRes
  type MatchK5[X <: Any] <: BranchRes = X match
    case 0 => Br0
    case -0.0 => Br1
    case 0.0f => Br2
    case "0" => Br3
    case _ => Br4
  def computeK5[X <: Any](x: X): MatchK5[X] = x match
    case _: 0 => Br0(14)
    case _: -0.0 => Br1(17)
    case _: 0.0f => Br2(37)
    case _: "0" => Br3(53)
    case _ => Br4(62)

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0137|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[0]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], 0]]))
    emit("K4", 0, showVal(computeK4(0)))
    try { val res: MatchK5[0] = computeK5[0](scala.compiletime.constValue[0]); emit("K5", 0, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 0, e.getMessage) }
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[-0.0]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], -0.0]]))
    emit("K4", 1, showVal(computeK4(-0.0)))
    try { val res: MatchK5[-0.0] = computeK5[-0.0](scala.compiletime.constValue[-0.0]); emit("K5", 1, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 1, e.getMessage) }
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[0.0f]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], 0.0f]]))
    emit("K4", 2, showVal(computeK4(0.0f)))
    try { val res: MatchK5[0.0f] = computeK5[0.0f](scala.compiletime.constValue[0.0f]); emit("K5", 2, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 2, e.getMessage) }
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1["0"]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], "0"]]))
    emit("K4", 3, showVal(computeK4("0")))
    try { val res: MatchK5["0"] = computeK5["0"](scala.compiletime.constValue["0"]); emit("K5", 3, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 3, e.getMessage) }
  }

  def main(args: Array[String]): Unit = run()
