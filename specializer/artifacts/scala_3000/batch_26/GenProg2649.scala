package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2649:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = f0(h2impl(y, (-1)), x)
  def f2(x: Int, y: Int): Int = ((0 - { val v609: Int = 0; 0 }) * f0(x, { val v816: Int = 3; 7 }))
  def f3(x: Int, y: Int): Int = h2impl(h2impl((1 * 3), ((-2) - 1)), f0(y, (false match { case true => (-1); case false => 0 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2[Y, (-1)], X]
  type F2[X <: Int, Y <: Int] = ((0 - (Tuple1[0] match { case Tuple1[v609] => ((v609 == v609) match { case true => 0 }) })) * F0[X, (Tuple1[3] match { case Tuple1[v816] => ((v816 == v816) match { case true => 7 }) })])
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H2[(1 * 3), ((-2) - 1)], F0[Y, (false match { case true => (-1); case false => 0 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H2[3, (-3)], ((Y <= 0) match { case true => 0; case false => Resf0_0[(Y - 1)] })]
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => (-1); case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 37]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 37]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 37]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 36]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 36]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 37]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 37]
