// Automatically translated from VLP_0183.scala by ARFATECT E2E VLP->TLP Translator
object TLP_VLP_0183:
  type If[C <: Boolean, T, E] = C match
    case true  => T
    case false => E

  type MatchH_0[S, P_a <: Int, P_b <: Int] = S match
    case 0 => 10
    case 1 => 20
    case _ => scala.compiletime.ops.int.`*`[P_a, 2]
  type ComputeK1[P_a <: Int, P_b <: Int] = If[scala.compiletime.ops.int.`<`[scala.compiletime.ops.int.`+`[P_a, P_b], scala.compiletime.ops.int.`*`[P_a, 2]], MatchH_0[scala.compiletime.ops.int.`+`[P_a, P_b], P_a, P_b], scala.compiletime.ops.int.`-`[scala.compiletime.ops.int.`+`[P_a, P_b], scala.compiletime.ops.int.`*`[P_a, 2]]]
  type ApplyK2[F[_ <: Int, _ <: Int], X <: Int, Y <: Int] = F[X, Y]

  transparent inline def computeK4(inline a: Int, inline b: Int): Any = {
    inline val t0: Int = (a + b)
    inline val t1: Int = (a * 2)
    (inline if (t0 < t1) then (inline t0 match {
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

  def emit(boundary: String, callIdx: Int, out: String): Unit =
    println(s"TLP|VLP_0183|$boundary|$callIdx|$out")

  def run(): Unit = {
    emit("K1", 0, showVal(scala.compiletime.constValue[ComputeK1[1, -4]]))
    emit("K2", 0, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], 1, -4]]))
    emit("K4", 0, showVal(computeK4(1, -4)))
    emit("K1", 1, showVal(scala.compiletime.constValue[ComputeK1[3, -2]]))
    emit("K2", 1, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], 3, -2]]))
    emit("K4", 1, showVal(computeK4(3, -2)))
    emit("K1", 2, showVal(scala.compiletime.constValue[ComputeK1[5, -3]]))
    emit("K2", 2, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], 5, -3]]))
    emit("K4", 2, showVal(computeK4(5, -3)))
    emit("K1", 3, showVal(scala.compiletime.constValue[ComputeK1[-1, -3]]))
    emit("K2", 3, showVal(scala.compiletime.constValue[ApplyK2[[P_a <: Int, P_b <: Int] =>> ComputeK1[P_a, P_b], -1, -3]]))
    emit("K4", 3, showVal(computeK4(-1, -3)))
  }

  def main(args: Array[String]): Unit = run()
