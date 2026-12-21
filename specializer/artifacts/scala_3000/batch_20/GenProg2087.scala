package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2087:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v231: Int = n; (true match { case true => 0; case false => (-2) }) }) })
  def f1(x: Int, y: Int): Int = (((2 / (-1)) < (7 + 2)) match { case true => ((0 - 3) - (false match { case true => 7; case false => 0 })); case false => (-1) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = f1(((false match { case true => 0; case false => 0 }) * 1), ((0 == 7) match { case true => (-2); case false => (7 + (-1)) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v231] => (true match { case true => 0; case false => (-2) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = (SafeDiv[2, (-1)] < (7 + 2)) match { case true => ((0 - 3) - (false match { case true => 7; case false => 0 })); case false => (-1) }
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] = F1[((false match { case true => 0; case false => 0 }) * 1), ((0 == 7) match { case true => (-2); case false => (7 + (-1)) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-3)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-3)]
