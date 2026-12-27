package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1012:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (((0 <= (-2)) match { case true => (false match { case true => (-2); case false => 7 }); case false => ((-1) / 0) }) % 0)
  def f3(x: Int, y: Int): Int = f0((f1(3, 0) % f0(0, 0)), (-1))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = SafeMod[((0 <= (-2)) match { case true => (false match { case true => (-2); case false => 7 }); case false => SafeDiv[(-1), 0] }), 0]
  type F3[X <: Int, Y <: Int] = F0[SafeMod[F1[3, 0], F0[0, 0]], (-1)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeMod[0, 0]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => (-1); case false => Resf0_0[(n_1 - 1), n_1] }) }) }
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), N] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
