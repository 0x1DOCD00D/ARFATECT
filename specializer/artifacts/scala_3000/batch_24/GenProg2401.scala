package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2401:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v315: Int = (-2); n }) })
  def f1(x: Int, y: Int): Int = ((!(2 < 7)) match { case true => ((2 == 0) match { case true => 3; case false => (2 * 1) }); case false => x })
  def f2(x: Int, y: Int): Int = (y / 0)
  def f3(x: Int, y: Int): Int = h1model((1 % h2impl(0, 1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(-2)] match { case Tuple1[v315] => ((v315 == v315) match { case true => N }) })] }
  type F1[X <: Int, Y <: Int] <: Int = ![(2 < 7)] match { case true => ((2 == 0) match { case true => 3; case false => (2 * 1) }); case false => X }
  type F2[X <: Int, Y <: Int] = SafeDiv[Y, 0]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[SafeMod[1, H2[0, 1]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H1[SafeMod[1, H2[0, 1]]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-3)]
