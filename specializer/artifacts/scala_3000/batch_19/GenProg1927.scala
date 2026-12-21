package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1927:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n % (false match { case true => 3; case false => 1 }))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = 3
  def f3(x: Int, y: Int): Int = ((((-1) match { case 0 => (-1); case 1 => 3 }) + 7) match { case 0 => { val v855: Int = { val v496: Int = 0; 0 }; y }; case 1 => ({ val v643: Int = (-2); 1 } % (0 / 2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[N, (false match { case true => 3; case false => 1 })]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = 3
  type F3[X <: Int, Y <: Int] <: Int = (((-1) match { case 0 => (-1); case 1 => 3 }) + 7) match { case 0 => (Tuple1[(Tuple1[0] match { case Tuple1[v496] => ((v496 == v496) match { case true => 0 }) })] match { case Tuple1[v855] => Y }); case 1 => SafeMod[(Tuple1[(-2)] match { case Tuple1[v643] => ((v643 == v643) match { case true => 1 }) }), SafeDiv[0, 2]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Stuck[(-1)] + 7) match { case 0 => Y; case 1 => SafeMod[1, 0] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
