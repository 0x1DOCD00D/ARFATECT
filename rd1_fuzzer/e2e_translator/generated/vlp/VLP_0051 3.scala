// ARFATECT E2E VLP Program: VLP_0051 (category: match_float)
object VLP_0051:
  final val cNaNF: Float = (0.0f / 0.0f)
  def compute(x: Float): Int = {
    (x match {
      case cNaNF => 19
      case -0.0f => 30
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
    println(s"CALL|VLP_0051|0|${showVal(compute(cNaNF))}")
    println(s"CALL|VLP_0051|1|${showVal(compute(0.0f))}")
    println(s"CALL|VLP_0051|2|${showVal(compute(-0.0f))}")
    println(s"CALL|VLP_0051|3|${showVal(compute(2.0f))}")
  }
