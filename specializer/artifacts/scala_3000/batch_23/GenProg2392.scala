package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2392:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((7 / 2), (2 match { case 0 => 2; case 1 => 0 }))) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = f1((-2), x)
  def f3(x: Int, y: Int): Int = (((-2) == (-1)) match { case true => (y % h1model(0)); case false => (f1(0, 7) % 0) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[SafeDiv[7, 2], (2 match { case 0 => 2; case 1 => 0 })]] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] = F1[(-2), X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((-2) == (-1)) match { case true => SafeMod[Y, H1[0]]; case false => SafeMod[F1[0, 7], 0] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[0, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
