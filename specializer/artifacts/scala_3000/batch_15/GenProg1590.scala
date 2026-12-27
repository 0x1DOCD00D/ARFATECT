package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1590:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (((1 != 1) match { case true => (7 match { case 0 => (-2); case 1 => 0; case w552 => 2 }); case false => (0 % 0) }) match { case 0 => 0; case 1 => 0; case w37 => 2 })
  def f3(x: Int, y: Int): Int = ((-2) + f2((0 match { case 0 => 0; case 1 => (-2); case w896 => 1 }), 2))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((1 != 1) match { case true => (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w552] => 2 }); case false => SafeMod[0, 0] })] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w37] => 2 }
  type F3[X <: Int, Y <: Int] = ((-2) + F2[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w896] => 1 }), 2])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = ((-2) + (Tuple1[SafeMod[0, 0]] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w37_1] => 2 }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
