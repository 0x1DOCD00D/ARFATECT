package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0426:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (((0 + 2) != (1 match { case 0 => 3; case 1 => 3; case w403 => (-1) })) match { case true => (x + (0 * (-2))); case false => f0(y, (7 match { case 0 => 7; case 1 => 0 })) })
  def f2(x: Int, y: Int): Int = (((-1) match { case 0 => (false match { case true => 0; case false => 7 }); case 1 => (1 * 3); case w723 => (7 * 1) }) + f0(y, (0 match { case 0 => 2; case 1 => 7; case w608 => 2 })))
  def f3(x: Int, y: Int): Int = (2 * h1model((0 match { case 0 => 0; case 1 => 0; case w658 => 7 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = ((0 + 2) != (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 3; case Tuple1[w403] => (-1) })) match { case true => (X + (0 * (-2))); case false => F0[Y, (7 match { case 0 => 7; case 1 => 0 })] }
  type F2[X <: Int, Y <: Int] = ((Tuple1[(-1)] match { case Tuple1[0] => (false match { case true => 0; case false => 7 }); case Tuple1[1] => (1 * 3); case Tuple1[w723] => (7 * 1) }) + F0[Y, (Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w608] => 2 })])
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (2 * H1[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w658] => 7 })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (2 * H1[0])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-6)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-6)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-6)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-6)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-6)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-6)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-6)]
