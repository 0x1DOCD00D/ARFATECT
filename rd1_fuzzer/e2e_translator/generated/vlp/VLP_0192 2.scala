// ARFATECT E2E VLP Program: VLP_0192 (category: nested_expr_stress)
object VLP_0192:
  def compute(a: Double, b: Double): Int = {
    val t0: Double = (a / b)
    val t1: Boolean = (t0 == t0)
    (if t1 then (t0 match {
      case -0.0 => 101
      case 0.0 => 102
      case _ => 103
    }) else 999)
  }

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0192|0|${showVal(compute(0.0, 0.0))}")
    println(s"CALL|VLP_0192|1|${showVal(compute(0.0, -1.0))}")
    println(s"CALL|VLP_0192|2|${showVal(compute(0.0, 1.0))}")
    println(s"CALL|VLP_0192|3|${showVal(compute(2.0, 1.0))}")
  }
