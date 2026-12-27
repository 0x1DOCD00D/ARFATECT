package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1466:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(((-1) - (-2)))) })
  def f1(x: Int, y: Int): Int = (((1 - 0) == { val v553: Int = 3; (-2) }) match { case true => ({ val v83: Int = 1; 3 } match { case 0 => (false match { case true => 0; case false => 3 }); case 1 => (-1) }); case false => y })
  def f2(x: Int, y: Int): Int = (7 / x)
  def f3(x: Int, y: Int): Int = ((h1model(2) match { case 0 => 0; case 1 => y }) + y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[((-1) - (-2))]] }
  type F1[X <: Int, Y <: Int] <: Int = ((1 - 0) == (Tuple1[3] match { case Tuple1[v553] => ((v553 == v553) match { case true => (-2) }) })) match { case true => ((Tuple1[1] match { case Tuple1[v83] => ((v83 == v83) match { case true => 3 }) }) match { case 0 => (false match { case true => 0; case false => 3 }); case 1 => (-1) }); case false => Y }
  type F2[X <: Int, Y <: Int] = SafeDiv[7, X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((H1[2] match { case 0 => 0; case 1 => Y }) + Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((H1[2] match { case 0 => 0; case 1 => Y }) + Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 8]
