// ARFATECT E2E VLP Program: VLP_0097 (category: match_cross_numeric)
object VLP_0097:
  def compute(x: Any): Int = {
    (x match {
      case 'A' => 12
      case 65 => 19
      case 65L => 32
      case _ => 55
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
    println(s"CALL|VLP_0097|0|${showVal(compute('A'))}")
    println(s"CALL|VLP_0097|1|${showVal(compute(65))}")
    println(s"CALL|VLP_0097|2|${showVal(compute(65L))}")
    println(s"CALL|VLP_0097|3|${showVal(compute("z"))}")
  }
