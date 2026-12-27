package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0144:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) % 0) % h1model((-2)))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (0 match { case 0 => y; case 1 => (-2); case w931 => (y match { case 0 => w931; case 1 => w931; case w1 => x }) })
  def f3(x: Int, y: Int): Int = (f2(h2impl((-1), 0), (7 - 7)) % 0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[SafeMod[(-2), 0], H1[(-2)]]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => Y; case Tuple1[1] => (-2); case Tuple1[w931] => (Tuple1[Y] match { case Tuple1[0] => w931; case Tuple1[1] => w931; case Tuple1[w1] => X }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F2[H2[(-1), 0], (7 - 7)], 0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[(Tuple1[H2[(-1), 0]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => 0 }) }), 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
