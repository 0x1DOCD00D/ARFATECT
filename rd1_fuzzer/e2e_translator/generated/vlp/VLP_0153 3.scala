// ARFATECT E2E VLP Program: VLP_0153 (category: match_int_str_bool)
object VLP_0153:
  def compute(x: Int): Int = {
    (x match {
      case -5 => (x + 10)
      case 2 => (x * 2)
      case 3 => 99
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
    println(s"CALL|VLP_0153|0|${showVal(compute(-5))}")
    println(s"CALL|VLP_0153|1|${showVal(compute(2))}")
    println(s"CALL|VLP_0153|2|${showVal(compute(3))}")
    println(s"CALL|VLP_0153|3|${showVal(compute(42))}")
  }
