// Automatically translated from VLP_0109.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0109:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type MatchH_0[S, P_x <: Any] = S match
    case 'A' => 10
    case 65 => 20
    case 65L => 36
    case _ => 59
  type ComputeK1[P_x <: Any] = MatchH_0[P_x, P_x]
  type ApplyK2[F[_ <: Any], X <: Any] = F[X]

  transparent inline def computeK4(inline x: Any): Any = {
    (inline x match {
      case 'A' => 10
      case 65 => 20
      case 65L => 36
      case _ => 59
    })
  }

  sealed trait BranchRes { def v: Int }
  final case class Br0(v: Int) extends BranchRes
  final case class Br1(v: Int) extends BranchRes
  final case class Br2(v: Int) extends BranchRes
  final case class Br3(v: Int) extends BranchRes
  type MatchK5[X <: Any] <: BranchRes = X match
    case 'A' => Br0
    case 65 => Br1
    case 65L => Br2
    case _ => Br3
  def computeK5[X <: Any](x: X): MatchK5[X] = x match
    case _: 'A' => Br0(10)
    case _: 65 => Br1(20)
    case _: 65L => Br2(36)
    case _ => Br3(59)

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0109|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1['A']]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], 'A']]))
    emit("K4", 0, showVal(computeK4('A')))
    try { val res: MatchK5['A'] = computeK5['A'](scala.compiletime.constValue['A']); emit("K5", 0, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 0, e.getMessage) }
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[65]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], 65]]))
    emit("K4", 1, showVal(computeK4(65)))
    try { val res: MatchK5[65] = computeK5[65](scala.compiletime.constValue[65]); emit("K5", 1, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 1, e.getMessage) }
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[65L]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], 65L]]))
    emit("K4", 2, showVal(computeK4(65L)))
    try { val res: MatchK5[65L] = computeK5[65L](scala.compiletime.constValue[65L]); emit("K5", 2, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 2, e.getMessage) }
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1["z"]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Any] =>> ComputeK1[P_x], "z"]]))
    emit("K4", 3, showVal(computeK4("z")))
    try { val res: MatchK5["z"] = computeK5["z"](scala.compiletime.constValue["z"]); emit("K5", 3, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 3, e.getMessage) }
  }

  def main(args: Array[String]): Unit = run()
