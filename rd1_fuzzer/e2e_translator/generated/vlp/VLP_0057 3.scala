// ARFATECT E2E VLP Program: VLP_0057 (category: match_float)
object VLP_0057:
  def compute(x: Float): Int = {
    (x match {
      case -0.0f => 10
      case 0.0f => 28
      case 1.0f => 47
      case _ => 65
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
    println(s"CALL|VLP_0057|0|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0057|1|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0057|2|${showVal(compute(1.0f))}")
    println(s"CALL|VLP_0057|3|${showVal(compute(2.0f))}")
  }
