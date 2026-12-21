package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0441:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (true match { case true => (((-2) match { case 0 => 2; case 1 => (-1); case w638 => 7 }) - y); case false => ((true match { case true => 2; case false => 2 }) match { case 0 => x; case 1 => (true match { case true => 3; case false => 0 }); case w192 => ((-1) * 1) }) })
  def f2(x: Int, y: Int): Int = (y / h1model(((-2) * 0)))
  def f3(x: Int, y: Int): Int = (0 * ((2 * 0) - f1(3, 7)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = true match { case true => ((Tuple1[(-2)] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w638] => 7 }) - Y); case false => (Tuple1[(true match { case true => 2; case false => 2 })] match { case Tuple1[0] => X; case Tuple1[1] => (true match { case true => 3; case false => 0 }); case Tuple1[w192] => ((-1) * 1) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[Y, H1[((-2) * 0)]]
  type F3[X <: Int, Y <: Int] = (0 * ((2 * 0) - F1[3, 7]))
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
