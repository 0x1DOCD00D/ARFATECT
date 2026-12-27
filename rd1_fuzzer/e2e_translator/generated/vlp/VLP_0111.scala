// ARFATECT E2E VLP Program: VLP_0111 (category: match_cross_numeric)
object VLP_0111:
  def compute(x: Any): Int = {
    (x match {
      case 1 => 8
      case 1L => 19
      case 1.0 => 43
      case _ => 53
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
    println(s"CALL|VLP_0111|0|${showVal(compute(1))}")
    println(s"CALL|VLP_0111|1|${showVal(compute(1L))}")
    println(s"CALL|VLP_0111|2|${showVal(compute(1.0))}")
    println(s"CALL|VLP_0111|3|${showVal(compute(2))}")
  }
