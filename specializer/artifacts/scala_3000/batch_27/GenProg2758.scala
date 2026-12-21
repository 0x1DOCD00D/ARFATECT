package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2758:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((true match { case true => 0; case false => (-2) }))) })
  def f1(x: Int, y: Int): Int = { val v964: Int = ((2 * (-1)) match { case 0 => y; case 1 => (true match { case true => 2; case false => 3 }); case w860 => (0 / (-1)) }); x }
  def f2(x: Int, y: Int): Int = 1
  def f3(x: Int, y: Int): Int = f0(y, (((-2) match { case 0 => (-2); case 1 => (-1) }) / (true match { case true => 3; case false => 1 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(true match { case true => 0; case false => (-2) })]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(2 * (-1))] match { case Tuple1[0] => Y; case Tuple1[1] => (true match { case true => 2; case false => 3 }); case Tuple1[w860] => SafeDiv[0, (-1)] })] match { case Tuple1[v964] => X }
  type F2[X <: Int, Y <: Int] = 1
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, Y, SafeDiv[((-2) match { case 0 => (-2); case 1 => (-1) }), (true match { case true => 3; case false => 1 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[Stuck[(-2)], 3]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => ((Y <= 0) match { case true => a_1; case false => Resf0_0[H1, (Y - 1), H1[0]] }) }) }
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), H1[0]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
