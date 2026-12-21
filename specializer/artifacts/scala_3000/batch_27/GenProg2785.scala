package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2785:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (false match { case true => (1 match { case 0 => 0; case 1 => (-1); case w111 => (-1) }); case false => h1model(2) })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = (f2(7, x) / ((1 == (-2)) match { case true => h2impl(3, 0); case false => 0 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (false match { case true => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w111] => (-1) }); case false => H1[2] })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] = 0
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[F2[7, X], ((1 == (-2)) match { case true => H2[3, 0]; case false => 0 })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[0, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
