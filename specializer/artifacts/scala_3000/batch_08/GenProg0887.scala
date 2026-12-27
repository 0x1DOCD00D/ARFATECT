package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0887:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = { val v143: Int = x; y }
  def f2(x: Int, y: Int): Int = ((2 < (-2)) match { case true => ((7 match { case 0 => 0; case 1 => 1; case w667 => 1 }) match { case 0 => y; case 1 => x; case w468 => (false match { case true => 7; case false => 0 }) }); case false => (((-2) != 7) match { case true => (3 % (-2)); case false => (false match { case true => 0; case false => 3 }) }) })
  def f3(x: Int, y: Int): Int = (y / f1(0, (2 match { case 0 => 3; case 1 => 3; case w533 => 0 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v143] => Y }
  type F2[X <: Int, Y <: Int] <: Int = (2 < (-2)) match { case true => (Tuple1[(Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w667] => 1 })] match { case Tuple1[0] => Y; case Tuple1[1] => X; case Tuple1[w468] => (false match { case true => 7; case false => 0 }) }); case false => (((-2) != 7) match { case true => SafeMod[3, (-2)]; case false => (false match { case true => 0; case false => 3 }) }) }
  type F3[X <: Int, Y <: Int] = SafeDiv[Y, F1[0, (Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 3; case Tuple1[w533] => 0 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[Y, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
