package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1597:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) + (-2)) - a)) })
  def f1(x: Int, y: Int): Int = (((0 match { case 0 => 7; case 1 => 1; case w420 => (-2) }) - ((-2) + 0)) + (((-2) match { case 0 => 3; case 1 => 1 }) * h2impl(0, (-1))))
  def f2(x: Int, y: Int): Int = 3
  def f3(x: Int, y: Int): Int = ({ val v664: Int = (1 - 2); ((-2) match { case 0 => 1; case 1 => 3 }) } % ((0 / (-2)) match { case 0 => (3 + 0); case 1 => y; case w918 => (1 / (-2)) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-2) + (-2)) - A)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (((Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w420] => (-2) }) - ((-2) + 0)) + (((-2) match { case 0 => 3; case 1 => 1 }) * H2[0, (-1)]))
  type F2[X <: Int, Y <: Int] = 3
  type F3[X <: Int, Y <: Int] = SafeMod[(Tuple1[(1 - 2)] match { case Tuple1[v664] => ((v664 == v664) match { case true => ((-2) match { case 0 => 1; case 1 => 3 }) }) }), (Tuple1[SafeDiv[0, (-2)]] match { case Tuple1[0] => (3 + 0); case Tuple1[1] => Y; case Tuple1[w918] => SafeDiv[1, (-2)] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[Stuck[(-2)], 3]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
