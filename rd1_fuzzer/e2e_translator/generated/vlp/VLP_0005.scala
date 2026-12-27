// ARFATECT E2E VLP Program: VLP_0005 (category: arith_cmp)
object VLP_0005:
  def compute(a: Double, b: Double): Boolean = {
    val t0: Double = (a / b)
    val t1: Double = ((1.0 / b) - (1.0 / b))
    (t0 == t1)
  }

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0005|0|${showVal(compute(0.0, 0.0))}")
    println(s"CALL|VLP_0005|1|${showVal(compute(-0.0, 0.0))}")
    println(s"CALL|VLP_0005|2|${showVal(compute(0.5, -1.0))}")
    println(s"CALL|VLP_0005|3|${showVal(compute(1.0, 0.0))}")
  }
