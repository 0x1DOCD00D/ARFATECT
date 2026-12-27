package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0091:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => ((-2) - 3); case 1 => { val v564: Int = (-1); 2 } })) })
  def f1(x: Int, y: Int): Int = { val v55: Int = (x * (false match { case true => 7; case false => 0 })); y }
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = h2impl(y, ((!true) match { case true => 7; case false => (-1) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N match { case 0 => ((-2) - 3); case 1 => (Tuple1[(-1)] match { case Tuple1[v564] => ((v564 == v564) match { case true => 2 }) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(X * (false match { case true => 7; case false => 0 }))] match { case Tuple1[v55] => ((v55 == v55) match { case true => Y }) }
  type F2[X <: Int, Y <: Int] = 0
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[Y, (![true] match { case true => 7; case false => (-1) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, (-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 4]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-5)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 13]
