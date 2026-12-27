package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2854:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!false) match { case true => (3 / 0); case false => 3 })) })
  def f1(x: Int, y: Int): Int = (((-1) match { case 0 => f0(0, 2); case 1 => f0(1, (-1)) }) match { case 0 => ((false && true) match { case true => 2; case false => (1 match { case 0 => 2; case 1 => (-1); case w384 => 3 }) }); case 1 => ((1 < 0) match { case true => (-2); case false => (1 match { case 0 => 0; case 1 => 2; case w732 => (-2) }) }); case w715 => ((false && true) match { case true => ((-2) / 0); case false => (true match { case true => 0; case false => 1 }) }) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (f1((false match { case true => 3; case false => (-2) }), (0 % 0)) - (y % x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (![false] match { case true => SafeDiv[3, 0]; case false => 3 })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((-1) match { case 0 => F0[0, 2]; case 1 => F0[1, (-1)] })] match { case Tuple1[0] => ((false && true) match { case true => 2; case false => (Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w384] => 3 }) }); case Tuple1[1] => ((1 < 0) match { case true => (-2); case false => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w732] => (-2) }) }); case Tuple1[w715] => ((false && true) match { case true => SafeDiv[(-2), 0]; case false => (true match { case true => 0; case false => 1 }) }) }
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] = (F1[(false match { case true => 3; case false => (-2) }), SafeMod[0, 0]] - SafeMod[Y, X])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = ((Tuple1[SafeMod[0, 0]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => (Tuple1[Stuck[(-1)]] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w715_2] => 0 }) }) }) - SafeMod[Y, 2])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
