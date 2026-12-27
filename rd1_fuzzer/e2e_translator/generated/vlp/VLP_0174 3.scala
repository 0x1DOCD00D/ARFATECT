// ARFATECT E2E VLP Program: VLP_0174 (category: match_int_str_bool)
object VLP_0174:
  def compute(x: Int): Int = {
    (x match {
      case 10 => (x + 10)
      case 0 => (x * 2)
      case -5 => 99
      case _ => (x - 1)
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
    println(s"CALL|VLP_0174|0|${showVal(compute(10))}")
    println(s"CALL|VLP_0174|1|${showVal(compute(0))}")
    println(s"CALL|VLP_0174|2|${showVal(compute(-5))}")
    println(s"CALL|VLP_0174|3|${showVal(compute(42))}")
  }
