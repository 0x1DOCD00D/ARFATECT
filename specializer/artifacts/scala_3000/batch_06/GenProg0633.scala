package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0633:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ({ val v709: Int = f0(0, 2); (7 match { case 0 => (-1); case 1 => 0; case w578 => (-1) }) } % (((-1) match { case 0 => 3; case 1 => 7 }) / y))
  def f2(x: Int, y: Int): Int = ((x match { case 0 => (-2); case 1 => (3 - (-1)); case w760 => w760 }) match { case 0 => f1(x, y); case 1 => x; case w737 => (f0((-2), 2) / 7) })
  def f3(x: Int, y: Int): Int = { val v107: Int = h2impl(h2impl(7, 2), (true match { case true => (-1); case false => 2 })); 1 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = SafeMod[(Tuple1[F0[0, 2]] match { case Tuple1[v709] => ((v709 == v709) match { case true => (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w578] => (-1) }) }) }), SafeDiv[((-1) match { case 0 => 3; case 1 => 7 }), Y]]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[X] match { case Tuple1[0] => (-2); case Tuple1[1] => (3 - (-1)); case Tuple1[w760] => w760 })] match { case Tuple1[0] => F1[X, Y]; case Tuple1[1] => X; case Tuple1[w737] => SafeDiv[F0[(-2), 2], 7] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[H2[7, 2], (true match { case true => (-1); case false => 2 })]] match { case Tuple1[v107] => ((v107 == v107) match { case true => 1 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[H2[7, 2], (-1)]] match { case Tuple1[v107_1] => ((v107_1 == v107_1) match { case true => 1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 1]
