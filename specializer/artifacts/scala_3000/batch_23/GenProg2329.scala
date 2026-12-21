package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2329:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!false) match { case true => a; case false => { val v914: Int = 3; (-2) } })) })
  def f1(x: Int, y: Int): Int = { val v885: Int = x; ((-2) + y) }
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = { val v590: Int = ((false match { case true => (-2); case false => (-2) }) % { val v860: Int = (-2); (-2) }); (((-1) <= 1) match { case true => 0; case false => (7 * (-1)) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (![false] match { case true => A; case false => (Tuple1[3] match { case Tuple1[v914] => ((v914 == v914) match { case true => (-2) }) }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v885] => ((-2) + Y) }
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(false match { case true => (-2); case false => (-2) }), (Tuple1[(-2)] match { case Tuple1[v860] => ((v860 == v860) match { case true => (-2) }) })]] match { case Tuple1[v590] => ((v590 == v590) match { case true => (((-1) <= 1) match { case true => 0; case false => (7 * (-1)) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
