package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0819:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ({ val v191: Int = y; 7 } + x)
  def f2(x: Int, y: Int): Int = (((true match { case true => 2; case false => 0 }) <= 2) match { case true => { val v275: Int = (0 / 1); { val v370: Int = (-1); 2 } }; case false => (y % (7 match { case 0 => (-1); case 1 => 7; case w64 => 0 })) })
  def f3(x: Int, y: Int): Int = (((true match { case true => (-1); case false => (-2) }) / (true match { case true => 0; case false => 2 })) match { case 0 => x; case 1 => f1(x, y) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[Y] match { case Tuple1[v191] => 7 }) + X)
  type F2[X <: Int, Y <: Int] <: Int = ((true match { case true => 2; case false => 0 }) <= 2) match { case true => (Tuple1[SafeDiv[0, 1]] match { case Tuple1[v275] => ((v275 == v275) match { case true => (Tuple1[(-1)] match { case Tuple1[v370] => ((v370 == v370) match { case true => 2 }) }) }) }); case false => SafeMod[Y, (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w64] => 0 })] }
  type F3[X <: Int, Y <: Int] <: Int = SafeDiv[(true match { case true => (-1); case false => (-2) }), (true match { case true => 0; case false => 2 })] match { case 0 => X; case 1 => F1[X, Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = SafeDiv[(-1), 0] match { case 0 => 2; case 1 => 9 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
