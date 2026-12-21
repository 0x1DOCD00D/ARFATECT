package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0841:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ((x < 1) match { case true => ((-1) match { case 0 => ((-1) match { case 0 => (-1); case 1 => 7 }); case 1 => { val v795: Int = 0; (-2) }; case w427 => ((-2) * (-2)) }); case false => (h1model(0) % x) })
  def f2(x: Int, y: Int): Int = ((x match { case 0 => 2; case 1 => y }) * 1)
  def f3(x: Int, y: Int): Int = ((-2) % 0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (X < 1) match { case true => (Tuple1[(-1)] match { case Tuple1[0] => ((-1) match { case 0 => (-1); case 1 => 7 }); case Tuple1[1] => (Tuple1[0] match { case Tuple1[v795] => ((v795 == v795) match { case true => (-2) }) }); case Tuple1[w427] => ((-2) * (-2)) }); case false => SafeMod[H1[0], X] }
  type F2[X <: Int, Y <: Int] = ((X match { case 0 => 2; case 1 => Y }) * 1)
  type F3[X <: Int, Y <: Int] = SafeMod[(-2), 0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[(-2), 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
