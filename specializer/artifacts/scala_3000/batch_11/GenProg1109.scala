package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1109:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((0 + 7), n)) })
  def f1(x: Int, y: Int): Int = ((h1model(7) * x) match { case 0 => ((-2) + x); case 1 => ((true match { case true => 7; case false => 3 }) + (true match { case true => 1; case false => (-1) })) })
  def f2(x: Int, y: Int): Int = h1model(x)
  def f3(x: Int, y: Int): Int = { val v731: Int = f2(f2(2, 0), h2impl(3, 0)); f1(7, y) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(0 + 7), N]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H1[7] * X) match { case 0 => ((-2) + X); case 1 => ((true match { case true => 7; case false => 3 }) + (true match { case true => 1; case false => (-1) })) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[H1, F2[H1, 2, 0], H2[3, 0]]] match { case Tuple1[v731] => ((v731 == v731) match { case true => F1[H1, 7, Y] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[2]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[H2[3, 0]] match { case Tuple1[y_2] => ((y_2 == y_2) match { case true => H1[x_1] }) }) }) })] match { case Tuple1[v731_3] => ((H1[7] * 7) match { case 0 => 5; case 1 => 8 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
