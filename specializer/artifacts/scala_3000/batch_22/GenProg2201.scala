package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2201:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((1 + (-1)))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (h1model(f1(0, (-2))) - { val v265: Int = y; { val v829: Int = 0; 3 } })
  def f3(x: Int, y: Int): Int = h1model(((7 + 0) + (7 match { case 0 => 0; case 1 => 1; case w160 => 2 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(1 + (-1))]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[F1[0, (-2)]] - (Tuple1[Y] match { case Tuple1[v265] => (Tuple1[0] match { case Tuple1[v829] => ((v829 == v829) match { case true => 3 }) }) }))
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((7 + 0) + (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w160] => 2 }))]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[9]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
