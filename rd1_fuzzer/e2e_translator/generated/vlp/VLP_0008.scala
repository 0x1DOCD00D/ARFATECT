// ARFATECT E2E VLP Program: VLP_0008 (category: arith_cmp)
object VLP_0008:
  def compute(a: Int, b: Int): Int = {
    val t0: Int = (a >> b)
    val t1: Int = math.abs(a)
    (if (t0 <= t1) then math.min(t0, 1) else t1)
  }

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0008|0|${showVal(compute(1, -1))}")
    println(s"CALL|VLP_0008|1|${showVal(compute(65, 0))}")
    println(s"CALL|VLP_0008|2|${showVal(compute(2147483647, 65))}")
    println(s"CALL|VLP_0008|3|${showVal(compute(65, -100))}")
  }
