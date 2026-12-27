package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2455:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => (-2); case false => 3 }) / a)) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = { val v116: Int = 1; (h1model(0) + (3 / 7)) }
  def f3(x: Int, y: Int): Int = h2impl(h2impl(y, (1 match { case 0 => 2; case 1 => (-2); case w688 => 1 })), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(false match { case true => (-2); case false => 3 }), A]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v116] => ((v116 == v116) match { case true => (H1[0] + SafeDiv[3, 7]) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H2[Y, (Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w688] => 1 })], Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H2[Y, (-2)], Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 14]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 14]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 14]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-10)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 14]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 38]
