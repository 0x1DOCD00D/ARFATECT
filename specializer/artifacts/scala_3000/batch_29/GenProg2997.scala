package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2997:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = { val v845: Int = h1model((true match { case true => 0; case false => 0 })); ((true match { case true => 7; case false => 1 }) + h2impl(3, (-1))) }
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = h2impl(({ val v175: Int = (-2); (-1) } * (1 + (-1))), ((2 % 0) / x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[(true match { case true => 0; case false => 0 })]] match { case Tuple1[v845] => ((v845 == v845) match { case true => ((true match { case true => 7; case false => 1 }) + H2[3, (-1)]) }) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((Tuple1[(-2)] match { case Tuple1[v175] => ((v175 == v175) match { case true => (-1) }) }) * (1 + (-1))), SafeDiv[SafeMod[2, 0], X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[0, SafeDiv[SafeMod[2, 0], 2]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
