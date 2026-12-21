package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1037:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(((-2) match { case 0 => 3; case 1 => 3; case w186 => 0 }))) })
  def f1(x: Int, y: Int): Int = (((!false) && (7 != 0)) match { case true => ((7 + 3) - x); case false => 0 })
  def f2(x: Int, y: Int): Int = ({ val v506: Int = (0 / 1); (1 match { case 0 => 1; case 1 => 3; case w305 => 7 }) } - f1(x, (true match { case true => 2; case false => 0 })))
  def f3(x: Int, y: Int): Int = (((-2) match { case 0 => (0 / (-2)); case 1 => f0((-2), 2); case w332 => h2impl((-2), 1) }) % ((1 + 2) * (0 / 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[(-2)] match { case Tuple1[0] => 3; case Tuple1[1] => 3; case Tuple1[w186] => 0 })]] }
  type F1[X <: Int, Y <: Int] <: Int = (![false] && (7 != 0)) match { case true => ((7 + 3) - X); case false => 0 }
  type F2[X <: Int, Y <: Int] = ((Tuple1[SafeDiv[0, 1]] match { case Tuple1[v506] => ((v506 == v506) match { case true => (Tuple1[1] match { case Tuple1[0] => 1; case Tuple1[1] => 3; case Tuple1[w305] => 7 }) }) }) - F1[X, (true match { case true => 2; case false => 0 })])
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[(-2)] match { case Tuple1[0] => SafeDiv[0, (-2)]; case Tuple1[1] => F0[H1, (-2), 2]; case Tuple1[w332] => H2[(-2), 1] }), ((1 + 2) * SafeDiv[0, 0])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[H2[(-2), 1], (3 * SafeDiv[0, 0])]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
