package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0320:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true match { case true => (-1); case false => (-1) }) match { case 0 => (3 / 2); case 1 => (true match { case true => (-1); case false => 3 }); case w969 => { val v520: Int = 7; 3 } })) })
  def f1(x: Int, y: Int): Int = (x * (0 / { val v173: Int = 0; 3 }))
  def f2(x: Int, y: Int): Int = ((f1(0, (-1)) * y) + x)
  def f3(x: Int, y: Int): Int = (1 / ((7 == 7) match { case true => 0; case false => (2 + (-2)) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(true match { case true => (-1); case false => (-1) })] match { case Tuple1[0] => SafeDiv[3, 2]; case Tuple1[1] => (true match { case true => (-1); case false => 3 }); case Tuple1[w969] => (Tuple1[7] match { case Tuple1[v520] => ((v520 == v520) match { case true => 3 }) }) })] }
  type F1[X <: Int, Y <: Int] = (X * SafeDiv[0, (Tuple1[0] match { case Tuple1[v173] => ((v173 == v173) match { case true => 3 }) })])
  type F2[X <: Int, Y <: Int] = ((F1[0, (-1)] * Y) + X)
  type F3[X <: Int, Y <: Int] = SafeDiv[1, ((7 == 7) match { case true => 0; case false => (2 + (-2)) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[1, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
