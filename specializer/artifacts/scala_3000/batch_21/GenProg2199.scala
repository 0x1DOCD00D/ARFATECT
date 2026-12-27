package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2199:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 - 7) match { case 0 => (3 / (-2)); case 1 => ((-2) match { case 0 => (-1); case 1 => 7; case w824 => 1 }); case w759 => w759 })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = ((((-1) match { case 0 => (-1); case 1 => 2; case w627 => 1 }) - ((-2) match { case 0 => 2; case 1 => 2; case w63 => 1 })) - h1model((1 - 7)))
  def f3(x: Int, y: Int): Int = { val v575: Int = y; (((-2) == 0) match { case true => x; case false => f2(7, 3) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(0 - 7)] match { case Tuple1[0] => SafeDiv[3, (-2)]; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w824] => 1 }); case Tuple1[w759] => w759 })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (((Tuple1[(-1)] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w627] => 1 }) - (Tuple1[(-2)] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w63] => 1 })) - H1[(1 - 7)])
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v575] => (((-2) == 0) match { case true => X; case false => F2[H1, 7, 3] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (0 - H1[(-6)])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
