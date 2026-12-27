// ARFATECT E2E VLP Program: VLP_0094 (category: match_float)
object VLP_0094:
  final val cNaN: Double = (0.0 / 0.0)
  def compute(x: Double): Int = {
    (x match {
      case cNaN => 20
      case 0.0 => 24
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
    println(s"CALL|VLP_0094|0|${showVal(compute(cNaN))}")
    println(s"CALL|VLP_0094|1|${showVal(compute((0.0 / 0.0)))}")
    println(s"CALL|VLP_0094|2|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0094|3|${showVal(compute(1.0))}")
  }
