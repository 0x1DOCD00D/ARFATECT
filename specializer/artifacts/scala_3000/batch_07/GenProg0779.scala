package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0779:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v83: Int = a; 1 }) })
  def f1(x: Int, y: Int): Int = ({ val v861: Int = y; (7 match { case 0 => 7; case 1 => 0; case w385 => (-2) }) } % (h2impl((-2), (-1)) match { case 0 => f0((-1), 0); case 1 => 0; case w78 => 2 }))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = (h1model(h2impl(1, (-2))) + x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[A] match { case Tuple1[v83] => 1 })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[Y] match { case Tuple1[v861] => (Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w385] => (-2) }) }), (Tuple1[H2[(-2), (-1)]] match { case Tuple1[0] => F0[(-1), 0]; case Tuple1[1] => 0; case Tuple1[w78] => 2 })]
  type F2[X <: Int, Y <: Int] = 0
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H1[H2[1, (-2)]] + X)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H1[H2[1, (-2)]] + 2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
