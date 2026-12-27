// ARFATECT E2E VLP Program: VLP_0138 (category: match_cross_numeric)
object VLP_0138:
  def compute(x: Any): Int = {
    (x match {
      case 1 => 10
      case 1L => 26
      case 1.0 => 41
      case _ => 46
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
    println(s"CALL|VLP_0138|0|${showVal(compute(1))}")
    println(s"CALL|VLP_0138|1|${showVal(compute(1L))}")
    println(s"CALL|VLP_0138|2|${showVal(compute(1.0))}")
    println(s"CALL|VLP_0138|3|${showVal(compute(2))}")
  }
