package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1057:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (false match { case true => (y % { val v110: Int = 2; (-1) }); case false => (0 / (3 match { case 0 => 3; case 1 => 7; case w160 => 0 })) })
  def f2(x: Int, y: Int): Int = { val v810: Int = { val v328: Int = (false match { case true => 0; case false => 2 }); 3 }; (y * f0((-2), 0)) }
  def f3(x: Int, y: Int): Int = f2((f1(0, 0) * 2), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = false match { case true => SafeMod[Y, (Tuple1[2] match { case Tuple1[v110] => ((v110 == v110) match { case true => (-1) }) })]; case false => SafeDiv[0, (Tuple1[3] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w160] => 0 })] }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(false match { case true => 0; case false => 2 })] match { case Tuple1[v328] => 3 })] match { case Tuple1[v810] => (Y * F0[(-2), 0]) }
  type F3[X <: Int, Y <: Int] = F2[(F1[0, 0] * 2), Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(SafeDiv[0, 0] * 2)] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Y * 0) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
