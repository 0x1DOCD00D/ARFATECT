package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2744:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((2 + (-1)))) })
  def f1(x: Int, y: Int): Int = (((0 % 1) / x) - (x / (-2)))
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = h2impl(f2((false match { case true => (-2); case false => 1 }), f1(2, 2)), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(2 + (-1))]] }
  type F1[X <: Int, Y <: Int] = (SafeDiv[SafeMod[0, 1], X] - SafeDiv[X, (-2)])
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F2[(false match { case true => (-2); case false => 1 }), F1[2, 2]], Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-1), Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-4)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-7)]
