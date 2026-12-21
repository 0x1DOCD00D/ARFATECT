package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2170:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => y; case 1 => ((1 <= 3) match { case true => (3 + 0); case false => (true match { case true => 0; case false => 2 }) }); case w641 => 1 })
  def f2(x: Int, y: Int): Int = (h1model((3 + 7)) match { case 0 => (f0((-1), 0) % x); case 1 => x })
  def f3(x: Int, y: Int): Int = (((0 != 7) || (false || true)) match { case true => 0; case false => ({ val v686: Int = 0; 2 } match { case 0 => 1; case 1 => (3 / 0) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => Y; case Tuple1[1] => ((1 <= 3) match { case true => (3 + 0); case false => (true match { case true => 0; case false => 2 }) }); case Tuple1[w641] => 1 }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H1[(3 + 7)] match { case 0 => SafeMod[F0[(-1), 0], X]; case 1 => X }
  type F3[X <: Int, Y <: Int] <: Int = ((0 != 7) || (false || true)) match { case true => 0; case false => ((Tuple1[0] match { case Tuple1[v686] => ((v686 == v686) match { case true => 2 }) }) match { case 0 => 1; case 1 => SafeDiv[3, 0] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
