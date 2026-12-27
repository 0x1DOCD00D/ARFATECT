// ARFATECT E2E VLP Program: VLP_0088 (category: match_float)
object VLP_0088:
  def compute(x: Double): Int = {
    (x match {
      case -0.0 => 3
      case 0.0 => 36
      case 1.0 => 41
      case _ => 78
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
    println(s"CALL|VLP_0088|0|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0088|1|${showVal(compute(-0.0))}")
    println(s"CALL|VLP_0088|2|${showVal(compute(1.0))}")
    println(s"CALL|VLP_0088|3|${showVal(compute(-1.0))}")
  }
