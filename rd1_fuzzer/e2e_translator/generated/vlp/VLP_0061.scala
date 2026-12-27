// ARFATECT E2E VLP Program: VLP_0061 (category: match_float)
object VLP_0061:
  def compute(x: Float): Int = {
    (x match {
      case -0.0f => 8
      case 0.0f => 25
      case 1.0f => 41
      case _ => 64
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
    println(s"CALL|VLP_0061|0|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0061|1|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0061|2|${showVal(compute(1.0f))}")
    println(s"CALL|VLP_0061|3|${showVal(compute(2.0f))}")
  }
