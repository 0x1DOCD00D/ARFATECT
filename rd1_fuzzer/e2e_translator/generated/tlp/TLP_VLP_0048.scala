// Automatically translated from VLP_0048.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0048:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type ComputeK1[P_a <: Int, P_b <: Int] = If[scala.compiletime.ops.int.`<=`[scala.compiletime.ops.int.`-`[P_a, P_b], scala.compiletime.ops.int.Negate[P_a]], scala.compiletime.ops.int.`Max`[scala.compiletime.ops.int.`-`[P_a, P_b], 1], scala.compiletime.ops.int.Negate[P_a]]
  type ApplyK2[F[_ <: Int, _ <: Int], X <: Int, Y <: Int] = F[X, Y]

  transparent inline def computeK4(inline a: Int, inline b: Int): Any = {
    inline val t0: Int = (a - b)
    inline val t1: Int = (-(a))
    (inline if (t0 <= t1) then math.max(t0, 1) else t1)
  }


  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0048|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[-1, 0]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], -1, 0]]))
    emit("K4", 0, showVal(computeK4(-1, 0)))
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[-2147483648, 2147483647]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], -2147483648, 2147483647]]))
    emit("K4", 1, showVal(computeK4(-2147483648, 2147483647)))
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[2, -2147483648]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], 2, -2147483648]]))
    emit("K4", 2, showVal(computeK4(2, -2147483648)))
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[31, 31]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], 31, 31]]))
    emit("K4", 3, showVal(computeK4(31, 31)))
  }

  def main(args: Array[String]): Unit = run()
