package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2639:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a * h1model((-2)))) })
  def f1(x: Int, y: Int): Int = f0(x, ((2 + (-1)) match { case 0 => (false match { case true => 3; case false => 1 }); case 1 => (3 % 3); case w528 => y }))
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = h1model(((true match { case true => 7; case false => (-2) }) + ((-2) % 2)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (A * H1[(-2)])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, X, (Tuple1[(2 + (-1))] match { case Tuple1[0] => (false match { case true => 3; case false => 1 }); case Tuple1[1] => SafeMod[3, 3]; case Tuple1[w528] => Y })]
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((true match { case true => 7; case false => (-2) }) + SafeMod[(-2), 2])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
