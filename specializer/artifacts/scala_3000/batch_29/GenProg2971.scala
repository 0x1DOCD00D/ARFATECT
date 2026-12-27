package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2971:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a / { val v627: Int = 3; (-1) })) })
  def f1(x: Int, y: Int): Int = f0(y, { val v254: Int = (false match { case true => (-1); case false => 0 }); v254 })
  def f2(x: Int, y: Int): Int = (y % 0)
  def f3(x: Int, y: Int): Int = ((7 * ((-2) * 0)) % h1model(h1model(0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[A, (Tuple1[3] match { case Tuple1[v627] => ((v627 == v627) match { case true => (-1) }) })]] }
  type F1[X <: Int, Y <: Int] = F0[Y, (Tuple1[(false match { case true => (-1); case false => 0 })] match { case Tuple1[v254] => v254 })]
  type F2[X <: Int, Y <: Int] = SafeMod[Y, 0]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(7 * ((-2) * 0)), H1[H1[0]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[0, H1[H1[0]]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
