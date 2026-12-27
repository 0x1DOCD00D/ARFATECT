package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2045:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v545: Int = 0; (0 match { case 0 => (-2); case 1 => (-2) }) }) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = (((7 / 1) match { case 0 => 1; case 1 => { val v195: Int = 0; 0 }; case w891 => ((-2) / (-1)) }) % (-1))
  def f3(x: Int, y: Int): Int = (f2(x, 1) match { case 0 => { val v851: Int = 0; ((-2) match { case 0 => 0; case 1 => 3 }) }; case 1 => { val v715: Int = 2; y }; case w587 => w587 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[0] match { case Tuple1[v545] => ((v545 == v545) match { case true => (0 match { case 0 => (-2); case 1 => (-2) }) }) })] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[X <: Int, Y <: Int] = SafeMod[(Tuple1[SafeDiv[7, 1]] match { case Tuple1[0] => 1; case Tuple1[1] => (Tuple1[0] match { case Tuple1[v195] => ((v195 == v195) match { case true => 0 }) }); case Tuple1[w891] => SafeDiv[(-2), (-1)] }), (-1)]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[F2[X, 1]] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[v851] => ((v851 == v851) match { case true => ((-2) match { case 0 => 0; case 1 => 3 }) }) }); case Tuple1[1] => (Tuple1[2] match { case Tuple1[v715] => ((v715 == v715) match { case true => Y }) }); case Tuple1[w587] => w587 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[(-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
