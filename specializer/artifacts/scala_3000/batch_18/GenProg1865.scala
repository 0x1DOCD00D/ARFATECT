package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1865:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = ({ val v712: Int = h1model(0); (0 * 1) } match { case 0 => x; case 1 => { val v756: Int = (3 + (-2)); (-1) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = 7
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Tuple1[H1[0]] match { case Tuple1[v712] => ((v712 == v712) match { case true => (0 * 1) }) }) match { case 0 => X; case 1 => (Tuple1[(3 + (-2))] match { case Tuple1[v756] => ((v756 == v756) match { case true => (-1) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (Tuple1[H1[0]] match { case Tuple1[v712_1] => ((v712_1 == v712_1) match { case true => 0 }) }) match { case 0 => 2; case 1 => (-1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 2]
