package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2345:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 * (-1)) / (false match { case true => 0; case false => 3 }))) })
  def f1(x: Int, y: Int): Int = (-1)
  def f2(x: Int, y: Int): Int = (h2impl(y, (-2)) - (7 / x))
  def f3(x: Int, y: Int): Int = (x match { case 0 => x; case 1 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(2 * (-1)), (false match { case true => 0; case false => 3 })]] }
  type F1[X <: Int, Y <: Int] = (-1)
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[Y, (-2)] - SafeDiv[7, X])
  type F3[X <: Int, Y <: Int] <: Int = X match { case 0 => X; case 1 => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck1 = summon[F3[0, 1] =:= 0]
