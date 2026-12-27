package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2475:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((y match { case 0 => ((-1) - (-1)); case 1 => (3 - (-2)); case w412 => y }) + ((7 <= 3) match { case true => y; case false => (0 / 0) }))
  def f2(x: Int, y: Int): Int = ({ val v789: Int = h1model((-1)); x } + ((!false) match { case true => h2impl((-2), (-1)); case false => (0 / 1) }))
  def f3(x: Int, y: Int): Int = f2(y, x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[Y] match { case Tuple1[0] => ((-1) - (-1)); case Tuple1[1] => (3 - (-2)); case Tuple1[w412] => Y }) + ((7 <= 3) match { case true => Y; case false => SafeDiv[0, 0] }))
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H1[(-1)]] match { case Tuple1[v789] => ((v789 == v789) match { case true => X }) }) + (![false] match { case true => H2[(-2), (-1)]; case false => SafeDiv[0, 1] }))
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H1, H2, Y, X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((Tuple1[H1[(-1)]] match { case Tuple1[v789_1] => ((v789_1 == v789_1) match { case true => Y }) }) + H2[(-2), (-1)])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-4)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-7)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-5)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-1)]
