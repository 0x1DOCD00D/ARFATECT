package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2456:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 == 0) match { case true => h1model((-1)); case false => (false match { case true => 7; case false => 3 }) })) })
  def f1(x: Int, y: Int): Int = ((y == y) match { case true => f0((1 - (-2)), y); case false => 7 })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ((h1model((-1)) match { case 0 => (false match { case true => (-2); case false => 7 }); case 1 => y; case w808 => w808 }) % (3 + h1model(1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((2 == 0) match { case true => H1[(-1)]; case false => (false match { case true => 7; case false => 3 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y == Y) match { case true => F0[H1, (1 - (-2)), Y]; case false => 7 }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[H1[(-1)]] match { case Tuple1[0] => (false match { case true => (-2); case false => 7 }); case Tuple1[1] => Y; case Tuple1[w808] => w808 }), (3 + H1[1])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[(Tuple1[H1[(-1)]] match { case Tuple1[0] => 7; case Tuple1[1] => Y; case Tuple1[w808_1] => w808_1 }), (3 + H1[1])]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
