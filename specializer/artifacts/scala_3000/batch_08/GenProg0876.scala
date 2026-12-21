package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0876:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = ((f0(0, (-2)) % (7 - 3)) match { case 0 => y; case 1 => (y / f0(2, (-2))) })
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = ({ val v235: Int = 3; (3 match { case 0 => 0; case 1 => 0 }) } + (0 / (0 match { case 0 => 0; case 1 => 3; case w94 => (-2) })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[X <: Int, Y <: Int] <: Int = SafeMod[F0[0, (-2)], (7 - 3)] match { case 0 => Y; case 1 => SafeDiv[Y, F0[2, (-2)]] }
  type F2[X <: Int, Y <: Int] = 7
  type F3[X <: Int, Y <: Int] = ((Tuple1[3] match { case Tuple1[v235] => ((v235 == v235) match { case true => (3 match { case 0 => 0; case 1 => 0 }) }) }) + SafeDiv[0, (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w94] => (-2) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Stuck[3] + SafeDiv[0, 0])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
