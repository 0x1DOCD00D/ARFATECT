// ARFATECT E2E VLP Program: VLP_0068 (category: match_float)
object VLP_0068:
  def compute(x: Double): Int = {
    (x match {
      case -0.0 => 15
      case 0.0 => 29
      case 1.0 => 48
      case _ => 69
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
    println(s"CALL|VLP_0068|0|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0068|1|${showVal(compute(-0.0))}")
    println(s"CALL|VLP_0068|2|${showVal(compute(1.0))}")
    println(s"CALL|VLP_0068|3|${showVal(compute(2.0))}")
  }
