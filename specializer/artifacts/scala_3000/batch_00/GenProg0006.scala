package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0006:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) != 7) match { case true => { val v131: Int = 0; 0 }; case false => { val v509: Int = (-2); (-2) } })) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = f0((y / (0 % 0)), ((0 / 1) match { case 0 => (true match { case true => 2; case false => 0 }); case 1 => (1 + 3) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) != 7) match { case true => (Tuple1[0] match { case Tuple1[v131] => ((v131 == v131) match { case true => 0 }) }); case false => (Tuple1[(-2)] match { case Tuple1[v509] => ((v509 == v509) match { case true => (-2) }) }) })] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = F0[SafeDiv[Y, SafeMod[0, 0]], (SafeDiv[0, 1] match { case 0 => (true match { case true => 2; case false => 0 }); case 1 => (1 + 3) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeDiv[Y, SafeMod[0, 0]]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 2; case false => Resf0_0[(n_1 - 1)] }) }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 0; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
