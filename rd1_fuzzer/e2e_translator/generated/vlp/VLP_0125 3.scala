// ARFATECT E2E VLP Program: VLP_0125 (category: match_cross_numeric)
object VLP_0125:
  def compute(x: Any): Int = {
    (x match {
      case 0 => 4
      case -0.0 => 17
      case 0.0f => 42
      case "0" => 49
      case _ => 66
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
    println(s"CALL|VLP_0125|0|${showVal(compute(0))}")
    println(s"CALL|VLP_0125|1|${showVal(compute(-0.0))}")
    println(s"CALL|VLP_0125|2|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0125|3|${showVal(compute("0"))}")
  }
