// ARFATECT E2E VLP Program: VLP_0093 (category: match_float)
object VLP_0093:
  def compute(x: Float): Int = {
    (x match {
      case -0.0f => 9
      case 0.0f => 32
      case 1.0f => 46
      case _ => 80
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
    println(s"CALL|VLP_0093|0|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0093|1|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0093|2|${showVal(compute(1.0f))}")
    println(s"CALL|VLP_0093|3|${showVal(compute(2.0f))}")
  }
