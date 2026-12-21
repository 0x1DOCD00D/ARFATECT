package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1187:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = ((y != y) match { case true => ((-2) - { val v421: Int = (-1); (-2) }); case false => x })
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = ((((-2) / (-2)) <= { val v843: Int = 3; (-1) }) match { case true => 7; case false => (y / f2(2, (-2))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = (Y != Y) match { case true => ((-2) - (Tuple1[(-1)] match { case Tuple1[v421] => ((v421 == v421) match { case true => (-2) }) })); case false => X }
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] <: Int = (SafeDiv[(-2), (-2)] <= (Tuple1[3] match { case Tuple1[v843] => ((v843 == v843) match { case true => (-1) }) })) match { case true => 7; case false => SafeDiv[Y, F2[2, (-2)]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[Y, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
