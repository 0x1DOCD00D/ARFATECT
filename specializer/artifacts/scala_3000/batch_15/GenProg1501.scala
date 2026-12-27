package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1501:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v800: Int = n; (true match { case true => 1; case false => 3 }) }) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((h2impl((-1), 2) match { case 0 => (3 match { case 0 => 1; case 1 => 7; case w567 => 3 }); case 1 => (-1); case w283 => f0(0, 0) }) / (x - (1 + 1)))
  def f3(x: Int, y: Int): Int = (x match { case 0 => ((false || false) match { case true => (true match { case true => 7; case false => 0 }); case false => (false match { case true => 7; case false => 0 }) }); case 1 => y; case w766 => f0(w766, f2(0, 0)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v800] => (true match { case true => 1; case false => 3 }) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[H2[(-1), 2]] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w567] => 3 }); case Tuple1[1] => (-1); case Tuple1[w283] => F0[0, 0] }), (X - (1 + 1))]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => ((false || false) match { case true => (true match { case true => 7; case false => 0 }); case false => (false match { case true => 7; case false => 0 }) }); case Tuple1[1] => Y; case Tuple1[w766] => F0[w766, F2[H2, 0, 0]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(Tuple1[H2[(-1), 2]] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w283_1] => 0 }), (-2)]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => 1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 1]
