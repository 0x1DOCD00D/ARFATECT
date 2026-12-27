package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0669:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model(7))) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = { val v652: Int = x; v652 }
  def f3(x: Int, y: Int): Int = { val v456: Int = h2impl(7, (1 / 0)); ((1 != 0) match { case true => f0((-1), 3); case false => (7 match { case 0 => (-2); case 1 => (-2); case w430 => 2 }) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[7]]] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v652] => v652 }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[7, SafeDiv[1, 0]]] match { case Tuple1[v456] => ((v456 == v456) match { case true => ((1 != 0) match { case true => F0[H1, (-1), 3]; case false => (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w430] => 2 }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[7, SafeDiv[1, 0]]] match { case Tuple1[v456_1] => ((v456_1 == v456_1) match { case true => 3 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
