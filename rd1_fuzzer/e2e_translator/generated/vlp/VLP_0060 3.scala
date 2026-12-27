// ARFATECT E2E VLP Program: VLP_0060 (category: match_float)
object VLP_0060:
  def compute(x: Double): Int = {
    (x match {
      case -0.0 => 19
      case 0.0 => 27
      case 1.0 => 53
      case _ => 76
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
    println(s"CALL|VLP_0060|0|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0060|1|${showVal(compute(-0.0))}")
    println(s"CALL|VLP_0060|2|${showVal(compute(1.0))}")
    println(s"CALL|VLP_0060|3|${showVal(compute(0.5))}")
  }
