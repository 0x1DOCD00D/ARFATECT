package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2368:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 <= (-1)) match { case true => 0; case false => (true match { case true => 2; case false => 7 }) })) })
  def f1(x: Int, y: Int): Int = (((7 * 1) == (0 * 1)) match { case true => (x % f0(7, 1)); case false => f0(((-1) match { case 0 => (-1); case 1 => 3 }), (true match { case true => 2; case false => (-2) })) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (f2({ val v951: Int = 7; 2 }, (1 match { case 0 => (-1); case 1 => 7; case w763 => 7 })) + 2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((3 <= (-1)) match { case true => 0; case false => (true match { case true => 2; case false => 7 }) })] }
  type F1[X <: Int, Y <: Int] <: Int = ((7 * 1) == (0 * 1)) match { case true => SafeMod[X, F0[7, 1]]; case false => F0[((-1) match { case 0 => (-1); case 1 => 3 }), (true match { case true => 2; case false => (-2) })] }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = (F2[(Tuple1[7] match { case Tuple1[v951] => ((v951 == v951) match { case true => 2 }) }), (Tuple1[1] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w763] => 7 })] + 2)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 9
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 9]
  val closedCheck1 = summon[F3[0, 1] =:= 9]
  val closedCheck2 = summon[F3[2, 1] =:= 9]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[1] =:= 9]
  val rtloCheck3 = summon[Resf3_0[4] =:= 9]
