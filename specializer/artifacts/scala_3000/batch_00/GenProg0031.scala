package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0031:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((3 * 3), a)) })
  def f1(x: Int, y: Int): Int = ({ val v433: Int = 0; (true match { case true => (-1); case false => 0 }) } - y)
  def f2(x: Int, y: Int): Int = ((y % (-2)) - ((false match { case true => 0; case false => 7 }) + { val v550: Int = (-1); 0 }))
  def f3(x: Int, y: Int): Int = ((f1((-1), 0) - 7) match { case 0 => 1; case 1 => ((1 + 7) / f0((-2), (-1))); case w752 => { val v245: Int = h2impl(1, 7); { val v462: Int = (-1); 0 } } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(3 * 3), A]] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[0] match { case Tuple1[v433] => ((v433 == v433) match { case true => (true match { case true => (-1); case false => 0 }) }) }) - Y)
  type F2[X <: Int, Y <: Int] = (SafeMod[Y, (-2)] - ((false match { case true => 0; case false => 7 }) + (Tuple1[(-1)] match { case Tuple1[v550] => ((v550 == v550) match { case true => 0 }) })))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(F1[(-1), 0] - 7)] match { case Tuple1[0] => 1; case Tuple1[1] => SafeDiv[(1 + 7), F0[H2, (-2), (-1)]]; case Tuple1[w752] => (Tuple1[H2[1, 7]] match { case Tuple1[v245] => ((v245 == v245) match { case true => (Tuple1[(-1)] match { case Tuple1[v462] => ((v462 == v462) match { case true => 0 }) }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[1, 7]] match { case Tuple1[v245_1] => ((v245_1 == v245_1) match { case true => 0 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
