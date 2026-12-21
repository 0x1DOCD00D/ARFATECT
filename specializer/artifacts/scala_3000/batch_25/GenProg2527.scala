package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2527:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!false) match { case true => a; case false => h1model((-2)) })) })
  def f1(x: Int, y: Int): Int = ((true match { case true => (2 * 1); case false => ((-2) match { case 0 => 0; case 1 => 0; case w383 => 1 }) }) + y)
  def f2(x: Int, y: Int): Int = h2impl(0, (-1))
  def f3(x: Int, y: Int): Int = ({ val v565: Int = y; (-2) } match { case 0 => 0; case 1 => x; case w448 => h2impl((-1), (2 / 7)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (![false] match { case true => A; case false => H1[(-2)] })] }
  type F1[X <: Int, Y <: Int] = ((true match { case true => (2 * 1); case false => (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w383] => 1 }) }) + Y)
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[0, (-1)]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[v565] => (-2) })] match { case Tuple1[0] => 0; case Tuple1[1] => X; case Tuple1[w448] => H2[(-1), SafeDiv[2, 7]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-1), 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-3)]
