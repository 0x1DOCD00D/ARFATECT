package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0365:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 3) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (f0({ val v34: Int = 0; 1 }, (7 match { case 0 => (-2); case 1 => 2; case w635 => 3 })) / ({ val v195: Int = 3; (-2) } / (3 / 1)))
  def f3(x: Int, y: Int): Int = (y * (((-1) / (-2)) / h2impl(2, 1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 3] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = SafeDiv[F0[(Tuple1[0] match { case Tuple1[v34] => ((v34 == v34) match { case true => 1 }) }), (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w635] => 3 })], SafeDiv[(Tuple1[3] match { case Tuple1[v195] => ((v195 == v195) match { case true => (-2) }) }), SafeDiv[3, 1]]]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (Y * SafeDiv[SafeDiv[(-1), (-2)], H2[2, 1]])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (Y * SafeDiv[0, H2[2, 1]])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
