// ARFATECT E2E VLP Program: VLP_0105 (category: match_cross_numeric)
object VLP_0105:
  def compute(x: Any): Int = {
    (x match {
      case 1 => 14
      case 1L => 23
      case 1.0 => 42
      case _ => 48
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
    println(s"CALL|VLP_0105|0|${showVal(compute(1))}")
    println(s"CALL|VLP_0105|1|${showVal(compute(1L))}")
    println(s"CALL|VLP_0105|2|${showVal(compute(1.0))}")
    println(s"CALL|VLP_0105|3|${showVal(compute(2))}")
  }
