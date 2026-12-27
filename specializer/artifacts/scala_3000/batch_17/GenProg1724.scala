package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1724:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(0) - (7 / (-2)))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = f0((((-2) + 3) + ((-2) match { case 0 => 2; case 1 => 7 })), (y - (true match { case true => 2; case false => (-1) })))
  def f3(x: Int, y: Int): Int = (f2((0 + 0), f2(1, 2)) + 7)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[0] - SafeDiv[7, (-2)])] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (((-2) + 3) + ((-2) match { case 0 => 2; case 1 => 7 })), (Y - (true match { case true => 2; case false => (-1) }))]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F2[H1, (0 + 0), F2[H1, 1, 2]] + 7)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((Tuple1[(Tuple1[(1 + Stuck[(-2)])] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 0; case false => Resf0_0[H1, (n_1 - 1), (H1[0] - (-3))] }) }) })] match { case Tuple1[y_2] => (Tuple1[(1 + Stuck[(-2)])] match { case Tuple1[n_3] => ((n_3 == n_3) match { case true => (Tuple1[(y_2 - 2)] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => ((n_3 <= 0) match { case true => a_4; case false => Resf0_0[H1, (n_3 - 1), (H1[0] - (-3))] }) }) }) }) }) }) + 7)
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), (H1[0] - (-3))] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
