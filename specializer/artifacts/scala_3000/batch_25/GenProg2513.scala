package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2513:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((7 + 2))) })
  def f1(x: Int, y: Int): Int = ((f0(2, 7) <= ((-1) / 2)) match { case true => ((3 < (-2)) match { case true => (false match { case true => 3; case false => (-1) }); case false => (7 match { case 0 => (-2); case 1 => 2; case w123 => (-2) }) }); case false => h2impl(f0(0, 7), h1model(0)) })
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = (((!false) match { case true => x; case false => (7 match { case 0 => (-1); case 1 => 7; case w378 => 7 }) }) / (h1model(2) match { case 0 => h2impl((-2), 2); case 1 => (3 % 7) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(7 + 2)]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[H1, 2, 7] <= SafeDiv[(-1), 2]) match { case true => ((3 < (-2)) match { case true => (false match { case true => 3; case false => (-1) }); case false => (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w123] => (-2) }) }); case false => H2[F0[H1, 0, 7], H1[0]] }
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(![false] match { case true => X; case false => (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w378] => 7 }) }), (H1[2] match { case 0 => H2[(-2), 2]; case 1 => SafeMod[3, 7] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeDiv[2, (H1[2] match { case 0 => H2[(-2), 2]; case 1 => 3 })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 0]
