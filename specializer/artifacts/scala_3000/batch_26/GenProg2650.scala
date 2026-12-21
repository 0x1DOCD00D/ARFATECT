package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2650:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = f0(((true && false) match { case true => (7 match { case 0 => 1; case 1 => (-2); case w796 => (-2) }); case false => ((-1) match { case 0 => 0; case 1 => 3 }) }), f0((true match { case true => (-2); case false => 0 }), (0 match { case 0 => (-1); case 1 => 0; case w336 => 0 })))
  def f3(x: Int, y: Int): Int = (h1model(y) % (f0(3, (-2)) / (0 * 3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] = F0[((true && false) match { case true => (Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w796] => (-2) }); case false => ((-1) match { case 0 => 0; case 1 => 3 }) }), F0[(true match { case true => (-2); case false => 0 }), (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w336] => 0 })]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H1[Y], SafeDiv[F0[3, (-2)], (0 * 3)]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[H1[Y], SafeDiv[1, 0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
