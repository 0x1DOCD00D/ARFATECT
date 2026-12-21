package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2276:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((7 + (-2)))) })
  def f1(x: Int, y: Int): Int = f0((-2), ((0 - 3) * 0))
  def f2(x: Int, y: Int): Int = (2 - (((-1) != (-2)) match { case true => h2impl(7, 2); case false => f1(7, (-1)) }))
  def f3(x: Int, y: Int): Int = ((h2impl(7, (-1)) match { case 0 => (3 match { case 0 => 2; case 1 => 1; case w310 => 2 }); case 1 => x; case w293 => h2impl(0, 7) }) + x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(7 + (-2))]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (-2), ((0 - 3) * 0)]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (2 - (((-1) != (-2)) match { case true => H2[7, 2]; case false => F1[H1, 7, (-1)] }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H2[7, (-1)]] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w310] => 2 }); case Tuple1[1] => X; case Tuple1[w293] => H2[0, 7] }) + X)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((Tuple1[H2[7, (-1)]] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w293_1] => H2[0, 7] }) + 2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-8)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-7)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-5)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-5)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-5)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-5)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-5)]
