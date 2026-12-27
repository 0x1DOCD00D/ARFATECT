package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0274:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) match { case 0 => 0; case 1 => 1 }) - h1model(3))) })
  def f1(x: Int, y: Int): Int = ((((-2) != (-1)) match { case true => { val v226: Int = 3; 0 }; case false => (false match { case true => 0; case false => (-2) }) }) / 0)
  def f2(x: Int, y: Int): Int = ((0 / { val v836: Int = 0; 3 }) - ((0 == (-2)) match { case true => ((-2) match { case 0 => 0; case 1 => 3 }); case false => (0 % 0) }))
  def f3(x: Int, y: Int): Int = ((h2impl((-2), (-1)) <= 0) match { case true => (3 % x); case false => ((0 % 0) % (false match { case true => 7; case false => (-2) })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (((-1) match { case 0 => 0; case 1 => 1 }) - H1[3])] }
  type F1[X <: Int, Y <: Int] = SafeDiv[(((-2) != (-1)) match { case true => (Tuple1[3] match { case Tuple1[v226] => ((v226 == v226) match { case true => 0 }) }); case false => (false match { case true => 0; case false => (-2) }) }), 0]
  type F2[X <: Int, Y <: Int] = (SafeDiv[0, (Tuple1[0] match { case Tuple1[v836] => ((v836 == v836) match { case true => 3 }) })] - ((0 == (-2)) match { case true => ((-2) match { case 0 => 0; case 1 => 3 }); case false => SafeMod[0, 0] }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H2[(-2), (-1)] <= 0) match { case true => SafeMod[3, X]; case false => SafeMod[SafeMod[0, 0], (false match { case true => 7; case false => (-2) })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (H2[(-2), (-1)] <= 0) match { case true => 1; case false => SafeMod[SafeMod[0, 0], (-2)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 1]
