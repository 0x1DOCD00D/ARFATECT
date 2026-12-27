package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2989:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = ((y - h2impl(3, (-1))) match { case 0 => 7; case 1 => f0(y, h1model((-2))) })
  def f2(x: Int, y: Int): Int = 1
  def f3(x: Int, y: Int): Int = (1 + { val v383: Int = ((-1) match { case 0 => (-2); case 1 => 3 }); h2impl(3, 1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y - H2[3, (-1)]) match { case 0 => 7; case 1 => F0[Y, H1[(-2)]] }
  type F2[X <: Int, Y <: Int] = 1
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (1 + (Tuple1[((-1) match { case 0 => (-2); case 1 => 3 })] match { case Tuple1[v383] => H2[3, 1] }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (1 + (Tuple1[Stuck[(-1)]] match { case Tuple1[v383_1] => H2[3, 1] }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
