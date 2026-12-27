package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0961:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-2) match { case 0 => h1model(0); case 1 => h2impl(2, (-1)); case w455 => ((-2) match { case 0 => 1; case 1 => 1; case w563 => 2 }) })) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((true match { case true => 0; case false => (-2) }) + ((-2) / 0)) match { case 0 => 0; case 1 => f0(y, y) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), (Tuple1[(-2)] match { case Tuple1[0] => H1[0]; case Tuple1[1] => H2[2, (-1)]; case Tuple1[w455] => (Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w563] => 2 }) })] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => 0; case false => (-2) }) + SafeDiv[(-2), 0]) match { case 0 => 0; case 1 => F0[H1, H2, Y, Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (0 + SafeDiv[(-2), 0]) match { case 0 => 0; case 1 => ((Y <= 0) match { case true => Y; case false => Resf0_1[(Y - 1)] }) }
  type Resf0_1[N <: Int] <: Int = (N <= 0) match { case true => 2; case false => Resf0_1[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
