// ARFATECT E2E VLP Program: VLP_0189 (category: nested_expr_stress)
object VLP_0189:
  def compute(a: Int, b: Int): Int = {
    val t0: Int = (a + b)
    val t1: Int = (a * 2)
    (if (t0 < t1) then (t0 match {
      case 0 => 10
      case 1 => 20
      case _ => t1
    }) else (t0 - t1))
  }

  def showVal(v: Any): String = v match {
    case d: Double if d.isNaN => "NaN(Double)"
    case d: Double => s"$d[0x${java.lang.Double.doubleToRawLongBits(d).toHexString}]"
    case f: Float if f.isNaN => "NaN(Float)"
    case f: Float => s"${f}f[0x${java.lang.Float.floatToRawIntBits(f).toHexString}]"
    case other => s"${other.toString}(${other.getClass.getSimpleName})"
  }

  def main(args: Array[String]): Unit = {
    println(s"CALL|VLP_0189|0|${showVal(compute(2, -4))}")
    println(s"CALL|VLP_0189|1|${showVal(compute(4, -5))}")
    println(s"CALL|VLP_0189|2|${showVal(compute(1, 0))}")
    println(s"CALL|VLP_0189|3|${showVal(compute(4, -1))}")
  }
