package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0724:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = f0(((0 % (-2)) % x), ((!true) match { case true => (-2); case false => (-1) }))
  def f2(x: Int, y: Int): Int = h1model((((-2) / (-1)) * h2impl(0, 7)))
  def f3(x: Int, y: Int): Int = h2impl(h1model({ val v105: Int = 7; (-1) }), h2impl(y, (-1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = F0[SafeMod[SafeMod[0, (-2)], X], (![true] match { case true => (-2); case false => (-1) })]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(SafeDiv[(-2), (-1)] * H2[0, 7])]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H1[(Tuple1[7] match { case Tuple1[v105] => ((v105 == v105) match { case true => (-1) }) })], H2[Y, (-1)]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H1[(-1)], H2[Y, (-1)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-10)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-10)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-10)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-7)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-10)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-19)]
