package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0265:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-2) * h1model(3))) })
  def f1(x: Int, y: Int): Int = (-1)
  def f2(x: Int, y: Int): Int = (x match { case 0 => 7; case 1 => x; case w506 => (h1model(1) % (0 * 7)) })
  def f3(x: Int, y: Int): Int = (y - f2(0, ((-1) match { case 0 => 3; case 1 => (-2); case w137 => 2 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((-2) * H1[3])] }
  type F1[X <: Int, Y <: Int] = (-1)
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => 7; case Tuple1[1] => X; case Tuple1[w506] => SafeMod[H1[1], (0 * 7)] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (Y - F2[H1, 0, (Tuple1[(-1)] match { case Tuple1[0] => 3; case Tuple1[1] => (-2); case Tuple1[w137] => 2 })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Y - 7)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-6)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-6)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-6)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-9)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-7)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-6)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-3)]
