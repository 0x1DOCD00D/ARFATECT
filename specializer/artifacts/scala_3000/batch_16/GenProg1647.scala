package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1647:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (((7 + 3) % (7 % (-1))) match { case 0 => f2(h2impl((-1), 7), (2 match { case 0 => 2; case 1 => 2; case w370 => (-2) })); case 1 => (h1model(7) * h1model((-2))); case w124 => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(7 + 3), SafeMod[7, (-1)]]] match { case Tuple1[0] => F2[H2[(-1), 7], (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w370] => (-2) })]; case Tuple1[1] => (H1[7] * H1[(-2)]); case Tuple1[w124] => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeMod[10, 0]] match { case Tuple1[0] => (Tuple1[H2[(-1), 7]] match { case Tuple1[x_c5] => ((x_c5 == x_c5) match { case true => x_c5 }) }); case Tuple1[1] => (H1[7] * H1[(-2)]); case Tuple1[w124_1] => 3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
