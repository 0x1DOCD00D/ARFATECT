// ARFATECT E2E VLP Program: VLP_0154 (category: match_int_str_bool)
object VLP_0154:
  def compute(s: String): Int = {
    (s match {
      case "alpha" => 1
      case "beta" => 2
      case "" => 0
      case _ => -1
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
    println(s"CALL|VLP_0154|0|${showVal(compute("alpha"))}")
    println(s"CALL|VLP_0154|1|${showVal(compute("beta"))}")
    println(s"CALL|VLP_0154|2|${showVal(compute(""))}")
    println(s"CALL|VLP_0154|3|${showVal(compute("gamma"))}")
  }
