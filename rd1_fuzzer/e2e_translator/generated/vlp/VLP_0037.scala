// ARFATECT E2E VLP Program: VLP_0037 (category: arith_cmp)
object VLP_0037:
  def compute(a: Float, b: Float): Boolean = {
    val t0: Float = (a % b)
    val t1: Float = (a % b)
    (t0 != t1)
  }

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0037|0|${showVal(compute(0.0f, 0.0f))}")
    println(s"CALL|VLP_0037|1|${showVal(compute(-0.0f, 0.0f))}")
    println(s"CALL|VLP_0037|2|${showVal(compute(2.0f, 2.0f))}")
    println(s"CALL|VLP_0037|3|${showVal(compute(1.0f, 0.0f))}")
  }
