package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1363:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => f0(x, ((-1) - 3)); case 1 => (x - (7 * (-1))); case w617 => (((-2) < 2) match { case true => f0(0, 1); case false => y }) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ((h1model((-1)) match { case 0 => 3; case 1 => h2impl(1, (-1)) }) - { val v327: Int = y; (7 / 7) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => F0[X, ((-1) - 3)]; case Tuple1[1] => (X - (7 * (-1))); case Tuple1[w617] => (((-2) < 2) match { case true => F0[0, 1]; case false => Y }) }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((H1[(-1)] match { case 0 => 3; case 1 => H2[1, (-1)] }) - (Tuple1[Y] match { case Tuple1[v327] => SafeDiv[7, 7] }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((H1[(-1)] match { case 0 => 3; case 1 => H2[1, (-1)] }) - 1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
