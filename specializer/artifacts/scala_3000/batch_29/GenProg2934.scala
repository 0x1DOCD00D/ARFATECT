package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2934:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) != 3) match { case true => n; case false => n })) })
  def f1(x: Int, y: Int): Int = h2impl(0, y)
  def f2(x: Int, y: Int): Int = { val v578: Int = 3; ((-2) - (3 match { case 0 => (-2); case 1 => 3; case w987 => 7 })) }
  def f3(x: Int, y: Int): Int = (x match { case 0 => (false match { case true => h2impl(7, 2); case false => (false match { case true => 1; case false => (-1) }) }); case 1 => { val v129: Int = y; 2 }; case w446 => (0 * (0 / 2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-2) != 3) match { case true => N; case false => N })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[0, Y]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[v578] => ((v578 == v578) match { case true => ((-2) - (Tuple1[3] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w987] => 7 })) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (false match { case true => H2[7, 2]; case false => (false match { case true => 1; case false => (-1) }) }); case Tuple1[1] => (Tuple1[Y] match { case Tuple1[v129] => 2 }); case Tuple1[w446] => (0 * SafeDiv[0, 2]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
