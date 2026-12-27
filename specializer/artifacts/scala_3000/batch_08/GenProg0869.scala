package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0869:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = { val v214: Int = y; { val v834: Int = { val v47: Int = 0; 1 }; (true match { case true => 3; case false => 7 }) } }
  def f2(x: Int, y: Int): Int = (0 + (-1))
  def f3(x: Int, y: Int): Int = (x / 0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v214] => (Tuple1[(Tuple1[0] match { case Tuple1[v47] => ((v47 == v47) match { case true => 1 }) })] match { case Tuple1[v834] => (true match { case true => 3; case false => 7 }) }) }
  type F2[X <: Int, Y <: Int] = (0 + (-1))
  type F3[X <: Int, Y <: Int] = SafeDiv[X, 0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[2, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
