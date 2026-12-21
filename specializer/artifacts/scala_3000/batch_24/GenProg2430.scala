package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2430:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model((-1)))) })
  def f1(x: Int, y: Int): Int = (((0 - (-1)) match { case 0 => ((-1) / 2); case 1 => y; case w777 => y }) * (x / f0(2, (-1))))
  def f2(x: Int, y: Int): Int = ((0 != 1) match { case true => (f1((-2), (-1)) match { case 0 => (0 match { case 0 => 0; case 1 => (-1); case w338 => 1 }); case 1 => (0 * 7); case w51 => (2 * 7) }); case false => ((0 % 7) match { case 0 => f0(0, 7); case 1 => (0 match { case 0 => 7; case 1 => 3; case w907 => 3 }) }) })
  def f3(x: Int, y: Int): Int = ((-1) % ((0 + 0) * h1model(0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[(-1)]]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(0 - (-1))] match { case Tuple1[0] => SafeDiv[(-1), 2]; case Tuple1[1] => Y; case Tuple1[w777] => Y }) * SafeDiv[X, F0[H1, 2, (-1)]])
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (0 != 1) match { case true => (Tuple1[F1[H1, (-2), (-1)]] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w338] => 1 }); case Tuple1[1] => (0 * 7); case Tuple1[w51] => (2 * 7) }); case false => (SafeMod[0, 7] match { case 0 => F0[H1, 0, 7]; case 1 => (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 3; case Tuple1[w907] => 3 }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(-1), ((0 + 0) * H1[0])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[(-1), (0 * H1[0])]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
