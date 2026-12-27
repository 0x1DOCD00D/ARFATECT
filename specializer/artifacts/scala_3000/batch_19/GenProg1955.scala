package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1955:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = (x - ((1 != 0) match { case true => y; case false => 2 }))
  def f2(x: Int, y: Int): Int = (((7 < (-2)) match { case true => { val v997: Int = 2; (-1) }; case false => y }) * (((-2) + 2) match { case 0 => (0 + 0); case 1 => (2 + 1); case w959 => (0 * 0) }))
  def f3(x: Int, y: Int): Int = (x match { case 0 => f1((3 * 7), x); case 1 => 0; case w208 => ((!true) match { case true => f1(2, 3); case false => ((-2) / (-2)) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] = (X - ((1 != 0) match { case true => Y; case false => 2 }))
  type F2[X <: Int, Y <: Int] = (((7 < (-2)) match { case true => (Tuple1[2] match { case Tuple1[v997] => ((v997 == v997) match { case true => (-1) }) }); case false => Y }) * (Tuple1[((-2) + 2)] match { case Tuple1[0] => (0 + 0); case Tuple1[1] => (2 + 1); case Tuple1[w959] => (0 * 0) }))
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => F1[(3 * 7), X]; case Tuple1[1] => 0; case Tuple1[w208] => (![true] match { case true => F1[2, 3]; case false => SafeDiv[(-2), (-2)] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 21]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
