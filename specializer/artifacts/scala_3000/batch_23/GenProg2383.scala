package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2383:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 3) })
  def f1(x: Int, y: Int): Int = h1model(((3 == 3) match { case true => y; case false => 0 }))
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = (({ val v428: Int = 1; 1 } == f1(3, 7)) match { case true => y; case false => ((0 <= 1) match { case true => { val v351: Int = 0; 3 }; case false => { val v665: Int = (-1); (-2) } }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 3] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((3 == 3) match { case true => Y; case false => 0 })]
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[v428] => ((v428 == v428) match { case true => 1 }) }) == F1[H1, 3, 7]) match { case true => Y; case false => ((0 <= 1) match { case true => (Tuple1[0] match { case Tuple1[v351] => ((v351 == v351) match { case true => 3 }) }); case false => (Tuple1[(-1)] match { case Tuple1[v665] => ((v665 == v665) match { case true => (-2) }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (1 == H1[7]) match { case true => Y; case false => 3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
