package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1566:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model((-2)))) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (x match { case 0 => { val v579: Int = y; f0(0, (-1)) }; case 1 => ({ val v664: Int = 7; 2 } - (-1)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[(-2)]]] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = X match { case 0 => (Tuple1[Y] match { case Tuple1[v579] => F0[H1, 0, (-1)] }); case 1 => ((Tuple1[7] match { case Tuple1[v664] => ((v664 == v664) match { case true => 2 }) }) - (-1)) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-1)]
