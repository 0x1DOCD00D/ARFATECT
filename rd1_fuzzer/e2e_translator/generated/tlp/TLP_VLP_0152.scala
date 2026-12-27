// Automatically translated from VLP_0152.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0152:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type MatchH_0[S, P_b <: Boolean] = S match
    case true => "yes"
    case false => "no"
  type ComputeK1[P_b <: Boolean] = MatchH_0[P_b, P_b]
  type ApplyK2[F[_ <: Boolean], X <: Boolean] = F[X]

  transparent inline def computeK4(inline b: Boolean): Any = {
    (inline b match {
      case true => "yes"
      case false => "no"
    })
  }

  sealed trait BranchRes { def v: String }
  final case class Br0(v: String) extends BranchRes
  final case class Br1(v: String) extends BranchRes
  type MatchK5[X <: Boolean] <: BranchRes = X match
    case true => Br0
    case false => Br1
  def computeK5[X <: Boolean](b: X): MatchK5[X] = b match
    case _: true => Br0("yes")
    case _: false => Br1("no")

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0152|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[true]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_b <: Boolean] =>> ComputeK1[P_b], true]]))
    emit("K4", 0, showVal(computeK4(true)))
    try { val res: MatchK5[true] = computeK5[true](scala.compiletime.constValue[true]); emit("K5", 0, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 0, e.getMessage) }
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[false]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_b <: Boolean] =>> ComputeK1[P_b], false]]))
    emit("K4", 1, showVal(computeK4(false)))
    try { val res: MatchK5[false] = computeK5[false](scala.compiletime.constValue[false]); emit("K5", 1, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 1, e.getMessage) }
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[scala.compiletime.ops.boolean.`&&`[true, false]]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_b <: Boolean] =>> ComputeK1[P_b], scala.compiletime.ops.boolean.`&&`[true, false]]]))
    emit("K4", 2, showVal(computeK4((true && false))))
    try { val res: MatchK5[scala.compiletime.ops.boolean.`&&`[true, false]] = computeK5[scala.compiletime.ops.boolean.`&&`[true, false]](scala.compiletime.constValue[scala.compiletime.ops.boolean.`&&`[true, false]]); emit("K5", 2, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 2, e.getMessage) }
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[scala.compiletime.ops.boolean.![false]]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_b <: Boolean] =>> ComputeK1[P_b], scala.compiletime.ops.boolean.![false]]]))
    emit("K4", 3, showVal(computeK4((!(false)))))
    try { val res: MatchK5[scala.compiletime.ops.boolean.![false]] = computeK5[scala.compiletime.ops.boolean.![false]](scala.compiletime.constValue[scala.compiletime.ops.boolean.![false]]); emit("K5", 3, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 3, e.getMessage) }
  }

  def main(args: Array[String]): Unit = run()
