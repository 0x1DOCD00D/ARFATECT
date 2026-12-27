package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0771:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(7) + a)) })
  def f1(x: Int, y: Int): Int = (((1 < 0) match { case true => (true match { case true => 0; case false => (-1) }); case false => x }) * y)
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = h2impl((x % 3), (((-1) match { case 0 => (-2); case 1 => 3; case w315 => 7 }) + (true match { case true => 0; case false => 1 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[7] + A)] }
  type F1[X <: Int, Y <: Int] = (((1 < 0) match { case true => (true match { case true => 0; case false => (-1) }); case false => X }) * Y)
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[SafeMod[X, 3], ((Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w315] => 7 }) + (true match { case true => 0; case false => 1 }))]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, 7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-10)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-7)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
