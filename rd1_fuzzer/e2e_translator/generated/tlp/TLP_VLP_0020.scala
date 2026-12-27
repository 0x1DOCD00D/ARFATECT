// Automatically translated from VLP_0020.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0020:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type ComputeK1[P_a <: Double, P_b <: Double] = scala.compiletime.ops.any.`!=`[scala.compiletime.ops.double.`-`[P_a, P_b], scala.compiletime.ops.double.`-`[scala.compiletime.ops.double.`/`[1.0, P_b], scala.compiletime.ops.double.`/`[1.0, P_b]]]
  type ApplyK2[F[_ <: Double, _ <: Double], X <: Double, Y <: Double] = F[X, Y]

  transparent inline def computeK4(inline a: Double, inline b: Double): Any = {
    inline val t0: Double = (a - b)
    inline val t1: Double = ((1.0 / b) - (1.0 / b))
    (t0 != t1)
  }


  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0020|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[0.0, 0.0]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], 0.0, 0.0]]))
    emit("K4", 0, showVal(computeK4(0.0, 0.0)))
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[-0.0, 0.0]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], -0.0, 0.0]]))
    emit("K4", 1, showVal(computeK4(-0.0, 0.0)))
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[1.0, 0.5]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], 1.0, 0.5]]))
    emit("K4", 2, showVal(computeK4(1.0, 0.5)))
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[-1.0, -0.0]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Double, P_b <: Double] =>> ComputeK1[P_a, P_b], -1.0, -0.0]]))
    emit("K4", 3, showVal(computeK4(-1.0, -0.0)))
  }

  def main(args: Array[String]): Unit = run()
