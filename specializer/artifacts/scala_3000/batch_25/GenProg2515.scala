package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2515:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 / (-1)) * ((-2) / 1))) })
  def f1(x: Int, y: Int): Int = (x * ((7 match { case 0 => 2; case 1 => (-2); case w135 => 3 }) match { case 0 => 0; case 1 => 0; case w473 => y }))
  def f2(x: Int, y: Int): Int = (h2impl(3, ((-1) match { case 0 => (-2); case 1 => 1; case w780 => 0 })) % h1model(((-2) * (-2))))
  def f3(x: Int, y: Int): Int = h2impl((-1), h1model((7 * (-1))))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeDiv[3, (-1)] * SafeDiv[(-2), 1])] }
  type F1[X <: Int, Y <: Int] = (X * (Tuple1[(Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w135] => 3 })] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w473] => Y }))
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H2[3, (Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => 1; case Tuple1[w780] => 0 })], H1[((-2) * (-2))]]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(-1), H1[(7 * (-1))]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-1), H1[(-7)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
