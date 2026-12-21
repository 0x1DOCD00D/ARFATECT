package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2150:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v782: Int = (true match { case true => 2; case false => 0 }); 0 }) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((-1) match { case 0 => y; case 1 => y; case w907 => (3 match { case 0 => (-1); case 1 => 7; case w522 => (-2) }) }) match { case 0 => 0; case 1 => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(true match { case true => 2; case false => 0 })] match { case Tuple1[v782] => 0 })] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = (Tuple1[(-1)] match { case Tuple1[0] => Y; case Tuple1[1] => Y; case Tuple1[w907] => (Tuple1[3] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w522] => (-2) }) }) match { case 0 => 0; case 1 => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[(-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
