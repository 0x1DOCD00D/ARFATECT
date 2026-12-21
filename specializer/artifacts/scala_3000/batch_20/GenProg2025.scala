package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2025:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 / 0) * { val v403: Int = 7; 7 })) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = ((!(1 != 2)) match { case true => (h1model(7) * f0(7, (-2))); case false => f0((1 - (-2)), x) })
  def f3(x: Int, y: Int): Int = (h2impl(((-2) - 0), (1 * 1)) match { case 0 => f0(f2(2, (-1)), f1(7, 0)); case 1 => 1; case w779 => h1model(((-1) match { case 0 => 0; case 1 => 2; case w545 => 1 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeDiv[1, 0] * (Tuple1[7] match { case Tuple1[v403] => ((v403 == v403) match { case true => 7 }) }))] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(1 != 2)] match { case true => (H1[7] * F0[7, (-2)]); case false => F0[(1 - (-2)), X] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[((-2) - 0), (1 * 1)]] match { case Tuple1[0] => F0[F2[H1, 2, (-1)], F1[7, 0]]; case Tuple1[1] => 1; case Tuple1[w779] => H1[(Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w545] => 1 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[(-2), 1]] match { case Tuple1[0] => Resf0_0[(Tuple1[(SafeDiv[1, 0] * 7)] match { case Tuple1[a_c13] => ((a_c13 == a_c13) match { case true => (Tuple1[(SafeDiv[1, 0] * 7)] match { case Tuple1[a_c14] => ((a_c14 == a_c14) match { case true => (Tuple1[(SafeDiv[1, 0] * 7)] match { case Tuple1[a_c15] => ((a_c15 == a_c15) match { case true => a_c15 }) }) }) }) }) }), 7]; case Tuple1[1] => 1; case Tuple1[w779_1] => H1[1] }
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), (SafeDiv[1, 0] * 7)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-2)]
