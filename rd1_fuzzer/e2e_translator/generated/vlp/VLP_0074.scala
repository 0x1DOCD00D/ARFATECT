// ARFATECT E2E VLP Program: VLP_0074 (category: match_float)
object VLP_0074:
  final val CNaN: Double = (0.0 / 0.0)
  def compute(x: Double): Int = {
    (x match {
      case CNaN => 14
      case 0.0 => 31
      case _ => 58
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
    println(s"CALL|VLP_0074|0|${showVal(compute(CNaN))}")
    println(s"CALL|VLP_0074|1|${showVal(compute((0.0 / 0.0)))}")
    println(s"CALL|VLP_0074|2|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0074|3|${showVal(compute(1.0))}")
  }
