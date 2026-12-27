// Automatically translated from VLP_0016.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0016:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type ComputeK1[P_a <: Double, P_b <: Double] = If[scala.compiletime.ops.double.`<=`[scala.compiletime.ops.double.`+`[0.0, 1.0], scala.compiletime.ops.double.`%`[P_b, P_a]], scala.compiletime.ops.double.`+`[scala.compiletime.ops.double.`+`[0.0, 1.0], 1.0], scala.compiletime.ops.double.`Min`[scala.compiletime.ops.double.`+`[0.0, 1.0], scala.compiletime.ops.double.`%`[P_b, P_a]]]
  type ApplyK2[F[_ <: Double, _ <: Double], X <: Double, Y <: Double] = F[X, Y]

  transparent inline def computeK4(inline a: Double, inline b: Double): Any = {
    inline val t0: Double = (0.0 + 1.0)
    inline val t1: Double = (b % a)
    (inline if (t0 <= t1) then (t0 + 1.0) else math.min(t0, t1))
  }


  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0016|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[0.0, 0.0]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], 0.0, 0.0]]))
    emit("K4", 0, showVal(computeK4(0.0, 0.0)))
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[-0.0, 0.0]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], -0.0, 0.0]]))
    emit("K4", 1, showVal(computeK4(-0.0, 0.0)))
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[1.0, 65.0]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], 1.0, 65.0]]))
    emit("K4", 2, showVal(computeK4(1.0, 65.0)))
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[1.0, -1.0]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], 1.0, -1.0]]))
    emit("K4", 3, showVal(computeK4(1.0, -1.0)))
  }

  def main(args: Array[String]): Unit = run()
