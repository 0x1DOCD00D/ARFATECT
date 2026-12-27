package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1645:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ((h1model((-1)) < (false match { case true => (-2); case false => 7 })) match { case true => h1model({ val v86: Int = 0; 0 }); case false => 7 })
  def f2(x: Int, y: Int): Int = { val v90: Int = { val v137: Int = { val v458: Int = 2; 3 }; x }; (x - x) }
  def f3(x: Int, y: Int): Int = { val v227: Int = (x - ((-1) * (-2))); (h1model((-1)) * (7 / 3)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H1[(-1)] < (false match { case true => (-2); case false => 7 })) match { case true => H1[(Tuple1[0] match { case Tuple1[v86] => ((v86 == v86) match { case true => 0 }) })]; case false => 7 }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[2] match { case Tuple1[v458] => ((v458 == v458) match { case true => 3 }) })] match { case Tuple1[v137] => X })] match { case Tuple1[v90] => (X - X) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(X - ((-1) * (-2)))] match { case Tuple1[v227] => ((v227 == v227) match { case true => (H1[(-1)] * SafeDiv[7, 3]) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (H1[(-1)] * 2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-4)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-4)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-4)]
