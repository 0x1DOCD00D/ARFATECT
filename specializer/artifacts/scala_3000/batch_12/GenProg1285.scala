package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1285:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = h1model((2 - ((-2) % 7)))
  def f2(x: Int, y: Int): Int = (((2 != 0) match { case true => f1(1, (-1)); case false => x }) * (0 / (0 match { case 0 => (-1); case 1 => 2; case w54 => 0 })))
  def f3(x: Int, y: Int): Int = (h2impl(((-1) % 0), 3) - ((-1) * (7 match { case 0 => 3; case 1 => 0 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(2 - SafeMod[(-2), 7])]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (((2 != 0) match { case true => F1[H1, 1, (-1)]; case false => X }) * SafeDiv[0, (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w54] => 0 })])
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[SafeMod[(-1), 0], 3] - ((-1) * (7 match { case 0 => 3; case 1 => 0 })))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H2[SafeMod[(-1), 0], 3] - ((-1) * Stuck[7]))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
