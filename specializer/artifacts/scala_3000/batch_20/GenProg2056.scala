package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2056:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model(7))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = h2impl(((2 % (-1)) / ((-2) * 0)), y)
  def f3(x: Int, y: Int): Int = (((!false) match { case true => f2(0, 0); case false => f2(0, 3) }) match { case 0 => x; case 1 => (-1); case w999 => (-1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[7]]] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[SafeDiv[SafeMod[2, (-1)], ((-2) * 0)], Y]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(![false] match { case true => F2[H2, 0, 0]; case false => F2[H2, 0, 3] })] match { case Tuple1[0] => X; case Tuple1[1] => (-1); case Tuple1[w999] => (-1) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[SafeDiv[0, 0], 0]] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w999_1] => (-1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
