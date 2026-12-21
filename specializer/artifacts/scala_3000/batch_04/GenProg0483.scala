package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0483:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (({ val v296: Int = 2; (-1) } == (0 % 2)) match { case true => ({ val v89: Int = (-1); 0 } / 2); case false => f0((1 % (-2)), 2) })
  def f3(x: Int, y: Int): Int = (0 % (f2(3, 2) % ((-2) - 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = ((Tuple1[2] match { case Tuple1[v296] => ((v296 == v296) match { case true => (-1) }) }) == SafeMod[0, 2]) match { case true => SafeDiv[(Tuple1[(-1)] match { case Tuple1[v89] => ((v89 == v89) match { case true => 0 }) }), 2]; case false => F0[SafeMod[1, (-2)], 2] }
  type F3[X <: Int, Y <: Int] = SafeMod[0, SafeMod[F2[3, 2], ((-2) - 0)]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[0, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
