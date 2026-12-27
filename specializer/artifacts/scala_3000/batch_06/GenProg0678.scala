package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0678:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = f0(y, 2)
  def f2(x: Int, y: Int): Int = f0({ val v508: Int = f0((-1), (-1)); y }, ((true match { case true => 2; case false => (-1) }) % f0((-2), 0)))
  def f3(x: Int, y: Int): Int = f2(0, y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[X <: Int, Y <: Int] = F0[Y, 2]
  type F2[X <: Int, Y <: Int] = F0[(Tuple1[F0[(-1), (-1)]] match { case Tuple1[v508] => ((v508 == v508) match { case true => Y }) }), SafeMod[(true match { case true => 2; case false => (-1) }), F0[(-2), 0]]]
  type F3[X <: Int, Y <: Int] = F2[0, Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeMod[2, 0]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => ((Y <= 0) match { case true => a_1; case false => Resf0_0[(Y - 1)] }) }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => (-1); case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
