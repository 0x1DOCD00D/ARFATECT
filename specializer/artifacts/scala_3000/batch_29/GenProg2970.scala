package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2970:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true && true) match { case true => 1; case false => (true match { case true => 1; case false => 7 }) })) })
  def f1(x: Int, y: Int): Int = ((f0((-1), 0) * (0 * 0)) match { case 0 => ({ val v432: Int = (-2); (-1) } % f0((-1), 0)); case 1 => x; case w206 => y })
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = (((!true) || ((-2) <= (-1))) match { case true => { val v446: Int = x; (7 - (-2)) }; case false => { val v143: Int = (3 - 1); 0 } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((true && true) match { case true => 1; case false => (true match { case true => 1; case false => 7 }) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(F0[(-1), 0] * (0 * 0))] match { case Tuple1[0] => SafeMod[(Tuple1[(-2)] match { case Tuple1[v432] => ((v432 == v432) match { case true => (-1) }) }), F0[(-1), 0]]; case Tuple1[1] => X; case Tuple1[w206] => Y }
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[X <: Int, Y <: Int] <: Int = (![true] || ((-2) <= (-1))) match { case true => (Tuple1[X] match { case Tuple1[v446] => (7 - (-2)) }); case false => (Tuple1[(3 - 1)] match { case Tuple1[v143] => ((v143 == v143) match { case true => 0 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 9
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 9]
  val closedCheck1 = summon[F3[0, 1] =:= 9]
  val closedCheck2 = summon[F3[2, 1] =:= 9]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[1] =:= 9]
  val rtloCheck3 = summon[Resf3_0[4] =:= 9]
