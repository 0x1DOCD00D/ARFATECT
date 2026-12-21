package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2526:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(7)) })
  def f1(x: Int, y: Int): Int = h2impl(x, 1)
  def f2(x: Int, y: Int): Int = ((((-2) match { case 0 => 1; case 1 => 0 }) match { case 0 => h1model(1); case 1 => (false match { case true => 3; case false => 0 }); case w338 => (0 * 2) }) match { case 0 => f0(f1(0, 3), (3 match { case 0 => (-2); case 1 => 3; case w665 => 7 })); case 1 => y; case w691 => ((0 / (-1)) match { case 0 => 1; case 1 => (true match { case true => 3; case false => 0 }); case w825 => h1model(2) }) })
  def f3(x: Int, y: Int): Int = h1model((0 / (3 / 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[7]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, 1]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[((-2) match { case 0 => 1; case 1 => 0 })] match { case Tuple1[0] => H1[1]; case Tuple1[1] => (false match { case true => 3; case false => 0 }); case Tuple1[w338] => (0 * 2) })] match { case Tuple1[0] => F0[H1, F1[H2, 0, 3], (Tuple1[3] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w665] => 7 })]; case Tuple1[1] => Y; case Tuple1[w691] => (Tuple1[SafeDiv[0, (-1)]] match { case Tuple1[0] => 1; case Tuple1[1] => (true match { case true => 3; case false => 0 }); case Tuple1[w825] => H1[2] }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[SafeDiv[0, SafeDiv[3, 0]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[SafeDiv[0, SafeDiv[3, 0]]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
