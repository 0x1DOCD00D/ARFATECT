package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1864:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((2 match { case 0 => 2; case 1 => 0 }))) })
  def f1(x: Int, y: Int): Int = ((0 * y) - (true match { case true => 7; case false => (3 match { case 0 => 2; case 1 => 0; case w80 => (-1) }) }))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ((((-2) + 1) <= (7 match { case 0 => (-1); case 1 => 0; case w207 => 2 })) match { case true => (-1); case false => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(2 match { case 0 => 2; case 1 => 0 })]] }
  type F1[X <: Int, Y <: Int] = ((0 * Y) - (true match { case true => 7; case false => (Tuple1[3] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w80] => (-1) }) }))
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = (((-2) + 1) <= (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w207] => 2 })) match { case true => (-1); case false => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
