package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2633:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v92: Int = n; (0 % (-2)) }) })
  def f1(x: Int, y: Int): Int = ((x != (7 - (-2))) match { case true => 7; case false => (((-2) match { case 0 => 0; case 1 => 0 }) match { case 0 => (false match { case true => (-2); case false => (-2) }); case 1 => 1; case w769 => f0((-1), 2) }) })
  def f2(x: Int, y: Int): Int = ((f0(0, (-1)) < f0(0, 3)) match { case true => (-2); case false => x })
  def f3(x: Int, y: Int): Int = ((y * x) match { case 0 => (1 / f0(0, 0)); case 1 => (false match { case true => (false match { case true => 7; case false => (-1) }); case false => x }); case w514 => ((0 * (-2)) - (0 - (-1))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v92] => SafeMod[0, (-2)] })] }
  type F1[X <: Int, Y <: Int] <: Int = (X != (7 - (-2))) match { case true => 7; case false => (Tuple1[((-2) match { case 0 => 0; case 1 => 0 })] match { case Tuple1[0] => (false match { case true => (-2); case false => (-2) }); case Tuple1[1] => 1; case Tuple1[w769] => F0[(-1), 2] }) }
  type F2[X <: Int, Y <: Int] <: Int = (F0[0, (-1)] < F0[0, 3]) match { case true => (-2); case false => X }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Y * X)] match { case Tuple1[0] => SafeDiv[1, F0[0, 0]]; case Tuple1[1] => (false match { case true => (false match { case true => 7; case false => (-1) }); case false => X }); case Tuple1[w514] => ((0 * (-2)) - (0 - (-1))) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Y * 2)] match { case Tuple1[0] => SafeDiv[1, 0]; case Tuple1[1] => 2; case Tuple1[w514_1] => (-1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
