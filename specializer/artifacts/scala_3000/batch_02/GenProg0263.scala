package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0263:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = h2impl(y, ((!true) match { case true => (1 match { case 0 => 7; case 1 => 0; case w75 => 2 }); case false => (7 match { case 0 => 3; case 1 => 1 }) }))
  def f2(x: Int, y: Int): Int = f1(7, ((0 + 0) match { case 0 => (-2); case 1 => f1((-2), 7) }))
  def f3(x: Int, y: Int): Int = h2impl((-1), 2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[Y, (![true] match { case true => (Tuple1[1] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w75] => 2 }); case false => (7 match { case 0 => 3; case 1 => 1 }) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, 7, ((0 + 0) match { case 0 => (-2); case 1 => F1[H2, (-2), 7] })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(-1), 2]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-1), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-5)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-5)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-5)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-5)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-5)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-5)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-5)]
