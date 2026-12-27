package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1670:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a % { val v63: Int = 0; 2 })) })
  def f1(x: Int, y: Int): Int = ({ val v836: Int = y; (0 % (-1)) } / (2 match { case 0 => f0(3, 7); case 1 => y; case w185 => (0 / 3) }))
  def f2(x: Int, y: Int): Int = (y / ((false match { case true => 7; case false => 3 }) - (true match { case true => 7; case false => 2 })))
  def f3(x: Int, y: Int): Int = ((2 % (true match { case true => 0; case false => 2 })) * ((3 + (-1)) - (-1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[A, (Tuple1[0] match { case Tuple1[v63] => ((v63 == v63) match { case true => 2 }) })]] }
  type F1[X <: Int, Y <: Int] = SafeDiv[(Tuple1[Y] match { case Tuple1[v836] => SafeMod[0, (-1)] }), (Tuple1[2] match { case Tuple1[0] => F0[3, 7]; case Tuple1[1] => Y; case Tuple1[w185] => SafeDiv[0, 3] })]
  type F2[X <: Int, Y <: Int] = SafeDiv[Y, ((false match { case true => 7; case false => 3 }) - (true match { case true => 7; case false => 2 }))]
  type F3[X <: Int, Y <: Int] = (SafeMod[2, (true match { case true => 0; case false => 2 })] * ((3 + (-1)) - (-1)))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (SafeMod[2, 0] * 3)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
