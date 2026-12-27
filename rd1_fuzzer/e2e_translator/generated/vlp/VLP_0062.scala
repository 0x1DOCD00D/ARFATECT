// ARFATECT E2E VLP Program: VLP_0062 (category: match_float)
object VLP_0062:
  final val CNaN: Double = (0.0 / 0.0)
  def compute(x: Double): Int = {
    (x match {
      case CNaN => 14
      case 0.0 => 28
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
    println(s"CALL|VLP_0062|0|${showVal(compute(CNaN))}")
    println(s"CALL|VLP_0062|1|${showVal(compute((0.0 / 0.0)))}")
    println(s"CALL|VLP_0062|2|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0062|3|${showVal(compute(1.0))}")
  }
