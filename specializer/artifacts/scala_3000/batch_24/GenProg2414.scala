package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2414:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) <= 3) match { case true => 0; case false => (7 * 0) })) })
  def f1(x: Int, y: Int): Int = ((h2impl(1, 1) + f0(0, 0)) + 0)
  def f2(x: Int, y: Int): Int = (((1 + 1) < { val v442: Int = 0; 7 }) match { case true => x; case false => (((-1) % 1) - y) })
  def f3(x: Int, y: Int): Int = ((false || (0 != 0)) match { case true => 2; case false => h2impl((0 % 0), x) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-2) <= 3) match { case true => 0; case false => (7 * 0) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((H2[1, 1] + F0[0, 0]) + 0)
  type F2[X <: Int, Y <: Int] <: Int = ((1 + 1) < (Tuple1[0] match { case Tuple1[v442] => ((v442 == v442) match { case true => 7 }) })) match { case true => X; case false => (SafeMod[(-1), 1] - Y) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (false || (0 != 0)) match { case true => 2; case false => H2[SafeMod[0, 0], X] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[SafeMod[0, 0], 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
