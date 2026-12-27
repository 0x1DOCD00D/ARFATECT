package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2592:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v554: Int = (3 match { case 0 => 1; case 1 => (-2); case w884 => 3 }); h1model((-2)) }) })
  def f1(x: Int, y: Int): Int = ({ val v749: Int = h1model(7); (2 / 2) } match { case 0 => { val v962: Int = 1; (1 - 2) }; case 1 => ((false match { case true => 1; case false => (-1) }) % (0 + 0)) })
  def f2(x: Int, y: Int): Int = { val v461: Int = { val v594: Int = (0 * 2); (true match { case true => (-1); case false => (-1) }) }; (y * (0 + 0)) }
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w884] => 3 })] match { case Tuple1[v554] => H1[(-2)] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Tuple1[H1[7]] match { case Tuple1[v749] => ((v749 == v749) match { case true => SafeDiv[2, 2] }) }) match { case 0 => (Tuple1[1] match { case Tuple1[v962] => ((v962 == v962) match { case true => (1 - 2) }) }); case 1 => SafeMod[(false match { case true => 1; case false => (-1) }), (0 + 0)] }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(0 * 2)] match { case Tuple1[v594] => ((v594 == v594) match { case true => (true match { case true => (-1); case false => (-1) }) }) })] match { case Tuple1[v461] => (Y * (0 + 0)) }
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
