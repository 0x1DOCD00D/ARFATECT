// Automatically translated from VLP_0059.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0059:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type T_CNaNF = scala.compiletime.ops.float.`/`[0.0f, 0.0f]
  final val CNaNF: Float = (0.0f / 0.0f)
  type MatchH_0[S, P_x <: Float] = S match
    case T_CNaNF => 20
    case -0.0f => 23
    case _ => 55
  type ComputeK1[P_x <: Float] = MatchH_0[P_x, P_x]
  type ApplyK2[F[_ <: Float], X <: Float] = F[X]

  transparent inline def computeK4(inline x: Float): Any = {
    (inline x match {
      case CNaNF => 20
      case -0.0f => 23
      case _ => 55
    })
  }

  sealed trait BranchRes { def v: Int }
  final case class Br0(v: Int) extends BranchRes
  final case class Br1(v: Int) extends BranchRes
  final case class Br2(v: Int) extends BranchRes
  type MatchK5[X <: Float] <: BranchRes = X match
    case T_CNaNF => Br0
    case -0.0f => Br1
    case _ => Br2
  def computeK5[X <: Float](x: X): MatchK5[X] = x match
    case _: T_CNaNF => Br0(20)
    case _: -0.0f => Br1(23)
    case _ => Br2(55)

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0059|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[T_CNaNF]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Float] =>> ComputeK1[P_x], T_CNaNF]]))
    emit("K4", 0, showVal(computeK4(CNaNF)))
    try { val res: MatchK5[T_CNaNF] = computeK5[T_CNaNF](scala.compiletime.constValue[T_CNaNF]); emit("K5", 0, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 0, e.getMessage) }
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[0.0f]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Float] =>> ComputeK1[P_x], 0.0f]]))
    emit("K4", 1, showVal(computeK4(0.0f)))
    try { val res: MatchK5[0.0f] = computeK5[0.0f](scala.compiletime.constValue[0.0f]); emit("K5", 1, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 1, e.getMessage) }
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[-0.0f]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Float] =>> ComputeK1[P_x], -0.0f]]))
    emit("K4", 2, showVal(computeK4(-0.0f)))
    try { val res: MatchK5[-0.0f] = computeK5[-0.0f](scala.compiletime.constValue[-0.0f]); emit("K5", 2, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 2, e.getMessage) }
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[2.0f]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_x <: Float] =>> ComputeK1[P_x], 2.0f]]))
    emit("K4", 3, showVal(computeK4(2.0f)))
    try { val res: MatchK5[2.0f] = computeK5[2.0f](scala.compiletime.constValue[2.0f]); emit("K5", 3, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 3, e.getMessage) }
  }

  def main(args: Array[String]): Unit = run()
