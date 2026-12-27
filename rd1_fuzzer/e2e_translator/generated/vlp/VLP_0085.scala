// ARFATECT E2E VLP Program: VLP_0085 (category: match_float)
object VLP_0085:
  def compute(x: Float): Int = {
    (x match {
      case -0.0f => 2
      case 0.0f => 29
      case 1.0f => 53
      case _ => 71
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
    println(s"CALL|VLP_0085|0|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0085|1|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0085|2|${showVal(compute(1.0f))}")
    println(s"CALL|VLP_0085|3|${showVal(compute(2.0f))}")
  }
