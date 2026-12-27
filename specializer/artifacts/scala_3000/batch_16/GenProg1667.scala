package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1667:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(a, h2impl(0, 0))) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = 2
  def f3(x: Int, y: Int): Int = (((true match { case true => 1; case false => 3 }) <= h1model((-1))) match { case true => { val v116: Int = f2(7, (-2)); (1 * (-1)) }; case false => (false match { case true => (-2); case false => (7 % 2) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[A, H2[0, 0]]] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] = 2
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => 1; case false => 3 }) <= H1[(-1)]) match { case true => (Tuple1[F2[7, (-2)]] match { case Tuple1[v116] => ((v116 == v116) match { case true => (1 * (-1)) }) }); case false => (false match { case true => (-2); case false => SafeMod[7, 2] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (1 <= H1[(-1)]) match { case true => (Tuple1[2] match { case Tuple1[v116_1] => ((v116_1 == v116_1) match { case true => (-1) }) }); case false => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
