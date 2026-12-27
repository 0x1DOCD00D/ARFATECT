package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1124:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => (1 match { case 0 => 0; case 1 => 3; case w289 => 3 }); case 1 => n })) })
  def f1(x: Int, y: Int): Int = 1
  def f2(x: Int, y: Int): Int = { val v335: Int = (y / (-1)); (y % (7 match { case 0 => (-2); case 1 => (-2); case w535 => (-1) })) }
  def f3(x: Int, y: Int): Int = (x / (y / (false match { case true => 7; case false => 0 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N match { case 0 => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w289] => 3 }); case 1 => N })] }
  type F1[X <: Int, Y <: Int] = 1
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[Y, (-1)]] match { case Tuple1[v335] => ((v335 == v335) match { case true => SafeMod[Y, (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w535] => (-1) })] }) }
  type F3[X <: Int, Y <: Int] = SafeDiv[X, SafeDiv[Y, (false match { case true => 7; case false => 0 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[2, SafeDiv[Y, 0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
