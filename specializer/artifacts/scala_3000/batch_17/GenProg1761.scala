package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1761:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = (((0 <= 0) || ((-1) != 0)) match { case true => 7; case false => 1 })
  def f2(x: Int, y: Int): Int = (false match { case true => h2impl(h2impl(3, 7), (2 match { case 0 => 7; case 1 => 3; case w249 => 0 })); case false => h1model((0 + (-2))) })
  def f3(x: Int, y: Int): Int = h1model(h2impl((7 / 0), ((-1) % 3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[X <: Int, Y <: Int] <: Int = ((0 <= 0) || ((-1) != 0)) match { case true => 7; case false => 1 }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = false match { case true => H2[H2[3, 7], (Tuple1[2] match { case Tuple1[0] => 7; case Tuple1[1] => 3; case Tuple1[w249] => 0 })]; case false => H1[(0 + (-2))] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[H2[SafeDiv[7, 0], SafeMod[(-1), 3]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H1[H2[SafeDiv[7, 0], (-1)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
