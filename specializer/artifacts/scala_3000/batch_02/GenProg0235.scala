package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0235:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(2)) })
  def f1(x: Int, y: Int): Int = (true match { case true => 3; case false => { val v185: Int = h2impl((-1), 3); { val v667: Int = 2; (-2) } } })
  def f2(x: Int, y: Int): Int = (((0 - 2) match { case 0 => { val v482: Int = (-1); 3 }; case 1 => y; case w227 => (3 * 0) }) / 2)
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[2]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = true match { case true => 3; case false => (Tuple1[H2[(-1), 3]] match { case Tuple1[v185] => ((v185 == v185) match { case true => (Tuple1[2] match { case Tuple1[v667] => ((v667 == v667) match { case true => (-2) }) }) }) }) }
  type F2[X <: Int, Y <: Int] = SafeDiv[(Tuple1[(0 - 2)] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[v482] => ((v482 == v482) match { case true => 3 }) }); case Tuple1[1] => Y; case Tuple1[w227] => (3 * 0) }), 2]
  type F3[X <: Int, Y <: Int] = Y
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
