package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1100:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n + a)) })
  def f1(x: Int, y: Int): Int = { val v695: Int = f0(h2impl(0, 3), y); (f0(0, (-2)) match { case 0 => v695; case 1 => (false match { case true => 7; case false => 3 }); case w387 => { val v845: Int = 0; (-2) } }) }
  def f2(x: Int, y: Int): Int = f0((y match { case 0 => ((-2) / 0); case 1 => (1 * 1) }), f0((0 match { case 0 => (-1); case 1 => 2; case w438 => 2 }), x))
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N + A)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H2[0, 3], Y]] match { case Tuple1[v695] => ((v695 == v695) match { case true => (Tuple1[F0[0, (-2)]] match { case Tuple1[0] => v695; case Tuple1[1] => (false match { case true => 7; case false => 3 }); case Tuple1[w387] => (Tuple1[0] match { case Tuple1[v845] => ((v845 == v845) match { case true => (-2) }) }) }) }) }
  type F2[X <: Int, Y <: Int] = F0[(Y match { case 0 => SafeDiv[(-2), 0]; case 1 => (1 * 1) }), F0[(Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w438] => 2 }), X]]
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
