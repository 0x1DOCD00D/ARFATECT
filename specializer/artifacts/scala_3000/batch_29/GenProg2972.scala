package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2972:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((false match { case true => (-2); case false => 0 }))) })
  def f1(x: Int, y: Int): Int = ((-2) / ((0 == 3) match { case true => y; case false => ((-2) / (-2)) }))
  def f2(x: Int, y: Int): Int = (f1((7 * (-2)), x) match { case 0 => ((2 match { case 0 => (-2); case 1 => (-2); case w25 => 0 }) % y); case 1 => ((true && true) match { case true => h2impl(1, 3); case false => f1(0, (-1)) }) })
  def f3(x: Int, y: Int): Int = ((f0((-1), (-2)) + ((-2) + 0)) + (x - f1(0, 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(false match { case true => (-2); case false => 0 })]] }
  type F1[X <: Int, Y <: Int] = SafeDiv[(-2), ((0 == 3) match { case true => Y; case false => SafeDiv[(-2), (-2)] })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = F1[(7 * (-2)), X] match { case 0 => SafeMod[(Tuple1[2] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w25] => 0 }), Y]; case 1 => ((true && true) match { case true => H2[1, 3]; case false => F1[0, (-1)] }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((F0[H1, (-1), (-2)] + ((-2) + 0)) + (X - F1[0, 0]))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
