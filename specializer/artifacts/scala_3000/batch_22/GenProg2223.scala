package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2223:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((7 * 7))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = h2impl((f1(0, 0) + (0 match { case 0 => 7; case 1 => 1; case w620 => 0 })), y)
  def f3(x: Int, y: Int): Int = (h1model({ val v324: Int = 2; 2 }) / ((1 / (-1)) / (3 match { case 0 => 1; case 1 => (-2) })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(7 * 7)]] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(F1[0, 0] + (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w620] => 0 })), Y]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[H1[(Tuple1[2] match { case Tuple1[v324] => ((v324 == v324) match { case true => 2 }) })], SafeDiv[SafeDiv[1, (-1)], (3 match { case 0 => 1; case 1 => (-2) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[H1[2], SafeDiv[(-1), Stuck[3]]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
