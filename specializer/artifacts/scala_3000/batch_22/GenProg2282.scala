package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2282:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 + 0) / (false match { case true => 1; case false => (-2) }))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ((h1model((-2)) / { val v312: Int = (-1); (-1) }) - ((1 != (-2)) match { case true => ((-1) match { case 0 => 0; case 1 => 7; case w667 => 7 }); case false => y }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(2 + 0), (false match { case true => 1; case false => (-2) })]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (SafeDiv[H1[(-2)], (Tuple1[(-1)] match { case Tuple1[v312] => ((v312 == v312) match { case true => (-1) }) })] - ((1 != (-2)) match { case true => (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w667] => 7 }); case false => Y }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (SafeDiv[H1[(-2)], (-1)] - 7)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-8)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-8)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-8)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-8)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-8)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-8)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-8)]
