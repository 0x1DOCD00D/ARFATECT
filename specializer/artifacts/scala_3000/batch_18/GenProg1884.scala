package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1884:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a / { val v271: Int = 7; 0 })) })
  def f1(x: Int, y: Int): Int = { val v978: Int = h2impl(1, x); ((true && false) match { case true => 0; case false => y }) }
  def f2(x: Int, y: Int): Int = h1model((x match { case 0 => (7 / 0); case 1 => (1 match { case 0 => (-2); case 1 => 1; case w326 => 3 }); case w447 => (0 + (-1)) }))
  def f3(x: Int, y: Int): Int = h2impl((-2), 7)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[A, (Tuple1[7] match { case Tuple1[v271] => ((v271 == v271) match { case true => 0 }) })]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[1, X]] match { case Tuple1[v978] => ((v978 == v978) match { case true => ((true && false) match { case true => 0; case false => Y }) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[X] match { case Tuple1[0] => SafeDiv[7, 0]; case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => (-2); case Tuple1[1] => 1; case Tuple1[w326] => 3 }); case Tuple1[w447] => (0 + (-1)) })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(-2), 7]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-2), 7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-13)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-13)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-13)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-13)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-13)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-13)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-13)]
