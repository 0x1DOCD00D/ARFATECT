// Automatically translated from VLP_0172.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0172:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type MatchH_0[S, P_s <: String] = S match
    case "alpha" => 1
    case "beta" => 2
    case "" => 0
    case _ => -1
  type ComputeK1[P_s <: String] = MatchH_0[P_s, P_s]
  type ApplyK2[F[_ <: String], X <: String] = F[X]

  transparent inline def computeK4(inline s: String): Any = {
    (inline s match {
      case "alpha" => 1
      case "beta" => 2
      case "" => 0
      case _ => -1
    })
  }

  sealed trait BranchRes { def v: Int }
  final case class Br0(v: Int) extends BranchRes
  final case class Br1(v: Int) extends BranchRes
  final case class Br2(v: Int) extends BranchRes
  final case class Br3(v: Int) extends BranchRes
  type MatchK5[X <: String] <: BranchRes = X match
    case "alpha" => Br0
    case "beta" => Br1
    case "" => Br2
    case _ => Br3
  def computeK5[X <: String](s: X): MatchK5[X] = s match
    case _: "alpha" => Br0(1)
    case _: "beta" => Br1(2)
    case _: "" => Br2(0)
    case _ => Br3(-1)

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0172|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1["alpha"]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_s <: String] =>> ComputeK1[P_s], "alpha"]]))
    emit("K4", 0, showVal(computeK4("alpha")))
    try { val res: MatchK5["alpha"] = computeK5["alpha"](scala.compiletime.constValue["alpha"]); emit("K5", 0, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 0, e.getMessage) }
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1["beta"]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_s <: String] =>> ComputeK1[P_s], "beta"]]))
    emit("K4", 1, showVal(computeK4("beta")))
    try { val res: MatchK5["beta"] = computeK5["beta"](scala.compiletime.constValue["beta"]); emit("K5", 1, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 1, e.getMessage) }
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[""]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_s <: String] =>> ComputeK1[P_s], ""]]))
    emit("K4", 2, showVal(computeK4("")))
    try { val res: MatchK5[""] = computeK5[""](scala.compiletime.constValue[""]); emit("K5", 2, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 2, e.getMessage) }
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1["gamma"]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_s <: String] =>> ComputeK1[P_s], "gamma"]]))
    emit("K4", 3, showVal(computeK4("gamma")))
    try { val res: MatchK5["gamma"] = computeK5["gamma"](scala.compiletime.constValue["gamma"]); emit("K5", 3, showVal(res.v)) } catch { case e: ClassCastException => emit("K5_CCE", 3, e.getMessage) }
  }

  def main(args: Array[String]): Unit = run()
