package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0438:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = h1model({ val v133: Int = h2impl((-1), 0); (false match { case true => 1; case false => 7 }) })
  def f3(x: Int, y: Int): Int = h1model({ val v314: Int = h2impl((-1), 7); { val v133: Int = 0; 7 } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[H2[(-1), 0]] match { case Tuple1[v133] => ((v133 == v133) match { case true => (false match { case true => 1; case false => 7 }) }) })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[H2[(-1), 7]] match { case Tuple1[v314] => ((v314 == v314) match { case true => (Tuple1[0] match { case Tuple1[v133] => ((v133 == v133) match { case true => 7 }) }) }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H1[(Tuple1[H2[(-1), 7]] match { case Tuple1[v314_1] => ((v314_1 == v314_1) match { case true => 7 }) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
