package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2462:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 + 0) / (false match { case true => 2; case false => 7 }))) })
  def f1(x: Int, y: Int): Int = (true match { case true => h1model(x); case false => 0 })
  def f2(x: Int, y: Int): Int = f1(f1((false match { case true => 0; case false => 3 }), (3 match { case 0 => 7; case 1 => (-1); case w82 => 2 })), (0 + h1model((-1))))
  def f3(x: Int, y: Int): Int = (f0(7, f2(0, 3)) - x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(1 + 0), (false match { case true => 2; case false => 7 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = true match { case true => H1[X]; case false => 0 }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, F1[H1, (false match { case true => 0; case false => 3 }), (Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => (-1); case Tuple1[w82] => 2 })], (0 + H1[(-1)])]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F0[7, F2[H1, 0, 3]] - X)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((Tuple1[(Tuple1[H1[3]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[(0 + H1[(-1)])] match { case Tuple1[y_2] => ((y_2 == y_2) match { case true => H1[x_1] }) }) }) })] match { case Tuple1[a_3] => 0 }) - 2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
