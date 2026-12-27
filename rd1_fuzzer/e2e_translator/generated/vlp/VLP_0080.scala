// ARFATECT E2E VLP Program: VLP_0080 (category: match_float)
object VLP_0080:
  def compute(x: Double): Int = {
    (x match {
      case -0.0 => 9
      case 0.0 => 34
      case 1.0 => 56
      case _ => 61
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
    println(s"CALL|VLP_0080|0|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0080|1|${showVal(compute(-0.0))}")
    println(s"CALL|VLP_0080|2|${showVal(compute(1.0))}")
    println(s"CALL|VLP_0080|3|${showVal(compute(0.5))}")
  }
