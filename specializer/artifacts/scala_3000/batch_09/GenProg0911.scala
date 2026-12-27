package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0911:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 match { case 0 => 0; case 1 => 1 }) + h1model((-2)))) })
  def f1(x: Int, y: Int): Int = (x % y)
  def f2(x: Int, y: Int): Int = { val v951: Int = h1model(1); (v951 * (7 * 0)) }
  def f3(x: Int, y: Int): Int = { val v226: Int = (x / x); ((false match { case true => 7; case false => 7 }) match { case 0 => x; case 1 => (true match { case true => (-1); case false => (-2) }) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((0 match { case 0 => 0; case 1 => 1 }) + H1[(-2)])] }
  type F1[X <: Int, Y <: Int] = SafeMod[X, Y]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[1]] match { case Tuple1[v951] => ((v951 == v951) match { case true => (v951 * (7 * 0)) }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[X, X]] match { case Tuple1[v226] => ((v226 == v226) match { case true => ((false match { case true => 7; case false => 7 }) match { case 0 => X; case 1 => (true match { case true => (-1); case false => (-2) }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
