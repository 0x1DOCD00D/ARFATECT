package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2772:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = { val v674: Int = x; (x match { case 0 => x; case 1 => (1 match { case 0 => (-2); case 1 => 0; case w636 => 3 }); case w759 => (false match { case true => 1; case false => 0 }) }) }
  def f2(x: Int, y: Int): Int = (x % y)
  def f3(x: Int, y: Int): Int = ((7 == (1 + (-2))) match { case true => (-1); case false => f2(7, 0) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v674] => (Tuple1[X] match { case Tuple1[0] => X; case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w636] => 3 }); case Tuple1[w759] => (false match { case true => 1; case false => 0 }) }) }
  type F2[X <: Int, Y <: Int] = SafeMod[X, Y]
  type F3[X <: Int, Y <: Int] <: Int = (7 == (1 + (-2))) match { case true => (-1); case false => F2[7, 0] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[7, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
