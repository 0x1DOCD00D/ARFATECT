// ARFATECT E2E VLP Program: VLP_0179 (category: match_int_str_bool)
object VLP_0179:
  def compute(b: Boolean): String = {
    (b match {
      case true => "yes"
      case false => "no"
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
    println(s"CALL|VLP_0179|0|${showVal(compute(true))}")
    println(s"CALL|VLP_0179|1|${showVal(compute(false))}")
    println(s"CALL|VLP_0179|2|${showVal(compute((true && false)))}")
    println(s"CALL|VLP_0179|3|${showVal(compute((!(false))))}")
  }
