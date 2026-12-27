// Automatically translated from VLP_0002.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0002:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type ComputeK1[P_a <: Float, P_b <: Float] = scala.compiletime.ops.any.`==`[scala.compiletime.ops.float.`/`[P_a, P_b], scala.compiletime.ops.float.`/`[P_a, P_b]]
  type ApplyK2[F[_ <: Float, _ <: Float], X <: Float, Y <: Float] = F[X, Y]

  transparent inline def computeK4(inline a: Float, inline b: Float): Any = {
    inline val t0: Float = (a / b)
    inline val t1: Float = (a / b)
    (t0 == t1)
  }


  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0002|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[0.0f, 0.0f]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Float, P_b <: Float] =>> ComputeK1[P_a, P_b], 0.0f, 0.0f]]))
    emit("K4", 0, showVal(computeK4(0.0f, 0.0f)))
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[-0.0f, 0.0f]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Float, P_b <: Float] =>> ComputeK1[P_a, P_b], -0.0f, 0.0f]]))
    emit("K4", 1, showVal(computeK4(-0.0f, 0.0f)))
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[-1.0f, -0.0f]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Float, P_b <: Float] =>> ComputeK1[P_a, P_b], -1.0f, -0.0f]]))
    emit("K4", 2, showVal(computeK4(-1.0f, -0.0f)))
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[1.0f, 0.0f]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Float, P_b <: Float] =>> ComputeK1[P_a, P_b], 1.0f, 0.0f]]))
    emit("K4", 3, showVal(computeK4(1.0f, 0.0f)))
  }

  def main(args: Array[String]): Unit = run()
