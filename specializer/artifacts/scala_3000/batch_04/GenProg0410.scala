package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0410:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true && false) match { case true => (1 + (-2)); case false => h1model(0) })) })
  def f1(x: Int, y: Int): Int = (((7 == 2) || (false && true)) match { case true => (((-1) - 0) * ((-1) * 7)); case false => ((0 - 1) / h1model(0)) })
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = { val v895: Int = { val v349: Int = f2(1, 0); ((-2) match { case 0 => 7; case 1 => 2 }) }; ((2 == (-1)) match { case true => f0(3, 2); case false => (0 match { case 0 => (-1); case 1 => 2 }) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((true && false) match { case true => (1 + (-2)); case false => H1[0] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((7 == 2) || (false && true)) match { case true => (((-1) - 0) * ((-1) * 7)); case false => SafeDiv[(0 - 1), H1[0]] }
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[F2[1, 0]] match { case Tuple1[v349] => ((v349 == v349) match { case true => ((-2) match { case 0 => 7; case 1 => 2 }) }) })] match { case Tuple1[v895] => ((2 == (-1)) match { case true => F0[H1, 3, 2]; case false => (0 match { case 0 => (-1); case 1 => 2 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Stuck[(-2)]] match { case Tuple1[v895_1] => (-1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
