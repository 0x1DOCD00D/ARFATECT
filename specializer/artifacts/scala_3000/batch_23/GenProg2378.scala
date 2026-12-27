package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2378:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (false match { case true => ((-2) % 1); case false => n })) })
  def f1(x: Int, y: Int): Int = ((((-1) + 2) + h1model(1)) / x)
  def f2(x: Int, y: Int): Int = h1model(x)
  def f3(x: Int, y: Int): Int = (((1 == (-2)) && (2 <= 2)) match { case true => 7; case false => h2impl({ val v989: Int = (-1); 7 }, (0 % 0)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (false match { case true => SafeMod[(-2), 1]; case false => N })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(((-1) + 2) + H1[1]), X]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((1 == (-2)) && (2 <= 2)) match { case true => 7; case false => H2[(Tuple1[(-1)] match { case Tuple1[v989] => ((v989 == v989) match { case true => 7 }) }), SafeMod[0, 0]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[7, SafeMod[0, 0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
