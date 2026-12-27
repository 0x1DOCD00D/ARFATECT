// ARFATECT E2E VLP Program: VLP_0075 (category: match_float)
object VLP_0075:
  final val CNaNF: Float = (0.0f / 0.0f)
  def compute(x: Float): Int = {
    (x match {
      case CNaNF => 14
      case -0.0f => 22
      case _ => 47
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
    println(s"CALL|VLP_0075|0|${showVal(compute(CNaNF))}")
    println(s"CALL|VLP_0075|1|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0075|2|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0075|3|${showVal(compute(2.0f))}")
  }
