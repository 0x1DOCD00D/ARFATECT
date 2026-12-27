// ARFATECT E2E VLP Program: VLP_0090 (category: match_float)
object VLP_0090:
  final val CNaN: Double = (0.0 / 0.0)
  def compute(x: Double): Int = {
    (x match {
      case CNaN => 1
      case 0.0 => 28
      case _ => 47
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
    println(s"CALL|VLP_0090|0|${showVal(compute(CNaN))}")
    println(s"CALL|VLP_0090|1|${showVal(compute((0.0 / 0.0)))}")
    println(s"CALL|VLP_0090|2|${showVal(compute(0.0))}")
    println(s"CALL|VLP_0090|3|${showVal(compute(1.0))}")
  }
