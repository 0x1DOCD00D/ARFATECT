package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0451:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = (h2impl(f0(1, 7), { val v180: Int = 2; 7 }) match { case 0 => y; case 1 => 2; case w963 => y })
  def f2(x: Int, y: Int): Int = ((y < h1model(7)) match { case true => (f0(1, 0) match { case 0 => { val v216: Int = 7; (-1) }; case 1 => (3 / 3); case w988 => x }); case false => (((-1) match { case 0 => 7; case 1 => 0; case w716 => (-1) }) / { val v483: Int = (-2); 7 }) })
  def f3(x: Int, y: Int): Int = 1

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[F0[1, 7], (Tuple1[2] match { case Tuple1[v180] => ((v180 == v180) match { case true => 7 }) })]] match { case Tuple1[0] => Y; case Tuple1[1] => 2; case Tuple1[w963] => Y }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y < H1[7]) match { case true => (Tuple1[F0[1, 0]] match { case Tuple1[0] => (Tuple1[7] match { case Tuple1[v216] => ((v216 == v216) match { case true => (-1) }) }); case Tuple1[1] => SafeDiv[3, 3]; case Tuple1[w988] => X }); case false => SafeDiv[(Tuple1[(-1)] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w716] => (-1) }), (Tuple1[(-2)] match { case Tuple1[v483] => ((v483 == v483) match { case true => 7 }) })] }
  type F3[X <: Int, Y <: Int] = 1
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
