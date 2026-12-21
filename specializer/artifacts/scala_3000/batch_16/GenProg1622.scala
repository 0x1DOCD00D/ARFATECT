package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1622:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 7) })
  def f1(x: Int, y: Int): Int = ((h2impl(3, 2) < y) match { case true => (x / (0 % (-2))); case false => 3 })
  def f2(x: Int, y: Int): Int = { val v895: Int = 2; (-2) }
  def f3(x: Int, y: Int): Int = { val v988: Int = y; (((-1) match { case 0 => 1; case 1 => 2 }) % (-1)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 7] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H2[3, 2] < Y) match { case true => SafeDiv[X, SafeMod[0, (-2)]]; case false => 3 }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[v895] => ((v895 == v895) match { case true => (-2) }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v988] => SafeMod[((-1) match { case 0 => 1; case 1 => 2 }), (-1)] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[Stuck[(-1)], (-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
