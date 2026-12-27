package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1882:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (7 - h1model(0))) })
  def f1(x: Int, y: Int): Int = (((0 < 2) && (true && false)) match { case true => 2; case false => f0((1 - 3), (false match { case true => 3; case false => 3 })) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ({ val v197: Int = h2impl(2, 2); (false match { case true => 2; case false => 1 }) } - h1model(f1(0, 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (7 - H1[0])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((0 < 2) && (true && false)) match { case true => 2; case false => F0[H1, (1 - 3), (false match { case true => 3; case false => 3 })] }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H2[2, 2]] match { case Tuple1[v197] => ((v197 == v197) match { case true => (false match { case true => 2; case false => 1 }) }) }) - H1[F1[H1, 0, 0]])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((Tuple1[H2[2, 2]] match { case Tuple1[v197_1] => ((v197_1 == v197_1) match { case true => 1 }) }) - H1[3])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-5)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-5)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-5)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-5)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-5)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-5)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-5)]
