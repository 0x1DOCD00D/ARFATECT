// ARFATECT E2E VLP Program: VLP_0006 (category: arith_cmp)
object VLP_0006:
  def compute(a: Double, b: Double): Double = {
    val t0: Double = math.max(a, 0.0)
    val t1: Double = (b % a)
    (if (t0 != t1) then (t0 + 1.0) else math.min(t0, t1))
  }

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0006|0|${showVal(compute(0.0, 0.0))}")
    println(s"CALL|VLP_0006|1|${showVal(compute(-0.0, 0.0))}")
    println(s"CALL|VLP_0006|2|${showVal(compute(-0.0, 65.0))}")
    println(s"CALL|VLP_0006|3|${showVal(compute(0.0, -1.0))}")
  }
