package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2697:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = f0(0, y)
  def f2(x: Int, y: Int): Int = (h2impl(y, y) match { case 0 => { val v21: Int = y; (false match { case true => 0; case false => (-2) }) }; case 1 => (0 * (false match { case true => 2; case false => (-2) })); case w527 => x })
  def f3(x: Int, y: Int): Int = (((3 + (-1)) match { case 0 => (true match { case true => 7; case false => 3 }); case 1 => 2 }) match { case 0 => x; case 1 => (7 % x); case w591 => 7 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = F0[0, Y]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[Y, Y]] match { case Tuple1[0] => (Tuple1[Y] match { case Tuple1[v21] => (false match { case true => 0; case false => (-2) }) }); case Tuple1[1] => (0 * (false match { case true => 2; case false => (-2) })); case Tuple1[w527] => X }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((3 + (-1)) match { case 0 => (true match { case true => 7; case false => 3 }); case 1 => 2 })] match { case Tuple1[0] => X; case Tuple1[1] => SafeMod[7, X]; case Tuple1[w591] => 7 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Stuck[2]] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w591_1] => 7 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
