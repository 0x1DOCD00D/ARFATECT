// Automatically translated from VLP_0074.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0074:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type T_CNaN = scala.compiletime.ops.double.`/`[0.0, 0.0]
  final val CNaN: Double = (0.0 / 0.0)
  type MatchH_0[S, P_x <: Double] = S match
    case T_CNaN => 14
    case 0.0 => 31
    case _ => 58
  type ComputeK1[P_x <: Double] = MatchH_0[P_x, P_x]
  type ApplyK2[F[_ <: Double], X <: Double] = F[X]

  transparent inline def computeK4(inline x: Double): Any = {
    (inline x match {
      case CNaN => 14
      case 0.0 => 31
      case _ => 58
    })
  }

  sealed trait BranchRes { def v: Int }
  final case class Br0(v: Int) extends BranchRes
  final case class Br1(v: Int) extends BranchRes
  final case class Br2(v: Int) extends BranchRes
  type MatchK5[X <: Double] <: BranchRes = X match
    case T_CNaN => Br0
    case 0.0 => Br1
    case _ => Br2
  def computeK5[X <: Double](x: X): MatchK5[X] = x match
    case _: T_CNaN => Br0(14)
    case _: 0.0 => Br1(31)
    case _ => Br2(58)

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0074|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[T_CNaN]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Double] =>> ComputeK1[P_x], T_CNaN]]))
    emit("K4", 0, showVal(computeK4(CNaN)))
    try { val res: MatchK5[T_CNaN] = computeK5[T_CNaN](scala.compiletime.constValue[T_CNaN]); emit("K5", 0, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 0, e.getMessage) }
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[scala.compiletime.ops.double.`/`[0.0, 0.0]]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Double] =>> ComputeK1[P_x], scala.compiletime.ops.double.`/`[0.0, 0.0]]]))
    emit("K4", 1, showVal(computeK4((0.0 / 0.0))))
    try { val res: MatchK5[scala.compiletime.ops.double.`/`[0.0, 0.0]] = computeK5[scala.compiletime.ops.double.`/`[0.0, 0.0]](scala.compiletime.constValue[scala.compiletime.ops.double.`/`[0.0, 0.0]]); emit("K5", 1, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 1, e.getMessage) }
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[0.0]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Double] =>> ComputeK1[P_x], 0.0]]))
    emit("K4", 2, showVal(computeK4(0.0)))
    try { val res: MatchK5[0.0] = computeK5[0.0](scala.compiletime.constValue[0.0]); emit("K5", 2, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 2, e.getMessage) }
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[1.0]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Double] =>> ComputeK1[P_x], 1.0]]))
    emit("K4", 3, showVal(computeK4(1.0)))
    try { val res: MatchK5[1.0] = computeK5[1.0](scala.compiletime.constValue[1.0]); emit("K5", 3, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 3, e.getMessage) }
  }

  def main(args: Array[String]): Unit = run()
