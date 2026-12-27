// ARFATECT E2E VLP Program: VLP_0081 (category: match_float)
object VLP_0081:
  def compute(x: Float): Int = {
    (x match {
      case -0.0f => 11
      case 0.0f => 33
      case 1.0f => 46
      case _ => 75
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
    println(s"CALL|VLP_0081|0|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0081|1|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0081|2|${showVal(compute(1.0f))}")
    println(s"CALL|VLP_0081|3|${showVal(compute(2.0f))}")
  }
