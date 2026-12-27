// Automatically translated from VLP_0014.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0014:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type ComputeK1[P_a <: Long, P_b <: Long] = If[scala.compiletime.ops.long.`<`[scala.compiletime.ops.long.`Min`[P_a, P_b], scala.compiletime.ops.long.`+`[scala.compiletime.ops.long.`Min`[P_a, P_b], 1L]], scala.compiletime.ops.long.`Min`[P_a, P_b], scala.compiletime.ops.long.`+`[scala.compiletime.ops.long.`Min`[P_a, P_b], 1L]]
  type ApplyK2[F[_ <: Long, _ <: Long], X <: Long, Y <: Long] = F[X, Y]

  transparent inline def computeK4(inline a: Long, inline b: Long): Any = {
    val t0: Long = math.min(a, b)
    val t1: Long = (t0 + 1L)
    (if (t0 < t1) then t0 else t1)
  }


  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0014|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[65L, 9223372036854775807L]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Long, P_b <: Long] =>> ComputeK1[P_a, P_b], 65L, 9223372036854775807L]]))
    emit("K4", 0, showVal(computeK4(65L, 9223372036854775807L)))
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[1L, 9223372036854775807L]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Long, P_b <: Long] =>> ComputeK1[P_a, P_b], 1L, 9223372036854775807L]]))
    emit("K4", 1, showVal(computeK4(1L, 9223372036854775807L)))
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[-9223372036854775808L, -10L]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Long, P_b <: Long] =>> ComputeK1[P_a, P_b], -9223372036854775808L, -10L]]))
    emit("K4", 2, showVal(computeK4(-9223372036854775808L, -10L)))
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[9223372036854775807L, 1L]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Long, P_b <: Long] =>> ComputeK1[P_a, P_b], 9223372036854775807L, 1L]]))
    emit("K4", 3, showVal(computeK4(9223372036854775807L, 1L)))
  }

  def main(args: Array[String]): Unit = run()
