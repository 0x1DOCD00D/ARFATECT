// ARFATECT E2E VLP Program: VLP_0077 (category: match_float)
object VLP_0077:
  def compute(x: Float): Int = {
    (x match {
      case -0.0f => 16
      case 0.0f => 21
      case 1.0f => 52
      case _ => 70
    })
  }

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0077|0|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0077|1|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0077|2|${showVal(compute(1.0f))}")
    println(s"CALL|VLP_0077|3|${showVal(compute(2.0f))}")
  }
