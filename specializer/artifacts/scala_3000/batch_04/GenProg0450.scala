package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0450:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v50: Int = (false match { case true => (-1); case false => 0 }); (1 * 7) }) })
  def f1(x: Int, y: Int): Int = f0(1, (y match { case 0 => (1 * (-1)); case 1 => 1; case w172 => (3 match { case 0 => 7; case 1 => 1 }) }))
  def f2(x: Int, y: Int): Int = ((y % 0) match { case 0 => (0 * (1 / (-2))); case 1 => ((0 == 7) match { case true => y; case false => y }); case w223 => ((-2) / (true match { case true => 2; case false => 7 })) })
  def f3(x: Int, y: Int): Int = f0((-1), ((7 match { case 0 => 7; case 1 => 0; case w839 => (-2) }) / (0 match { case 0 => (-2); case 1 => 7 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(false match { case true => (-1); case false => 0 })] match { case Tuple1[v50] => (1 * 7) })] }
  type F1[X <: Int, Y <: Int] = F0[1, (Tuple1[Y] match { case Tuple1[0] => (1 * (-1)); case Tuple1[1] => 1; case Tuple1[w172] => (3 match { case 0 => 7; case 1 => 1 }) })]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[Y, 0]] match { case Tuple1[0] => (0 * SafeDiv[1, (-2)]); case Tuple1[1] => ((0 == 7) match { case true => Y; case false => Y }); case Tuple1[w223] => SafeDiv[(-2), (true match { case true => 2; case false => 7 })] }
  type F3[X <: Int, Y <: Int] = F0[(-1), SafeDiv[(Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w839] => (-2) }), (0 match { case 0 => (-2); case 1 => 7 })]]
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
