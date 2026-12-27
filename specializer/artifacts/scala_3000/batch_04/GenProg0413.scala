package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0413:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (0 match { case 0 => ((2 / 0) * (0 match { case 0 => 3; case 1 => 3; case w444 => (-2) })); case 1 => (f0(7, 2) match { case 0 => { val v820: Int = (-2); (-1) }; case 1 => f0((-2), 1) }); case w795 => (-1) })
  def f3(x: Int, y: Int): Int = ((((-2) + 7) match { case 0 => ((-1) / 2); case 1 => y }) / h2impl(y, (false match { case true => 3; case false => 3 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => (SafeDiv[2, 0] * (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 3; case Tuple1[w444] => (-2) })); case Tuple1[1] => (F0[7, 2] match { case 0 => (Tuple1[(-2)] match { case Tuple1[v820] => ((v820 == v820) match { case true => (-1) }) }); case 1 => F0[(-2), 1] }); case Tuple1[w795] => (-1) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(((-2) + 7) match { case 0 => SafeDiv[(-1), 2]; case 1 => Y }), H2[Y, (false match { case true => 3; case false => 3 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeDiv[Stuck[5], H2[Y, 3]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
