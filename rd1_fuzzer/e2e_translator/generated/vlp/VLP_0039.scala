// ARFATECT E2E VLP Program: VLP_0039 (category: arith_cmp)
object VLP_0039:
  def compute(a: Long, b: Long): Long = {
    val t0: Long = (a * b)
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

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0039|0|${showVal(compute(1L, -1L))}")
    println(s"CALL|VLP_0039|1|${showVal(compute(65L, 9223372036854775807L))}")
    println(s"CALL|VLP_0039|2|${showVal(compute(64L, 9223372036854775807L))}")
    println(s"CALL|VLP_0039|3|${showVal(compute(-9223372036854775808L, -10L))}")
  }
