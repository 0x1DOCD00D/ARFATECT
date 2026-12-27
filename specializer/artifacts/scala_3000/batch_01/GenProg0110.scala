package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0110:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v833: Int = (-1); v833 }) })
  def f1(x: Int, y: Int): Int = (y + (false match { case true => (true match { case true => 0; case false => 0 }); case false => h2impl(7, 2) }))
  def f2(x: Int, y: Int): Int = ((h1model((-1)) / (7 + (-1))) * 1)
  def f3(x: Int, y: Int): Int = (((1 < 3) match { case true => f2(0, 7); case false => (-1) }) match { case 0 => (x - 0); case 1 => { val v229: Int = y; (1 * 1) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(-1)] match { case Tuple1[v833] => ((v833 == v833) match { case true => v833 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (Y + (false match { case true => (true match { case true => 0; case false => 0 }); case false => H2[7, 2] }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (SafeDiv[H1[(-1)], (7 + (-1))] * 1)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((1 < 3) match { case true => F2[H1, 0, 7]; case false => (-1) }) match { case 0 => (X - 0); case 1 => (Tuple1[Y] match { case Tuple1[v229] => (1 * 1) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (SafeDiv[H1[(-1)], 6] * 1) match { case 0 => 2; case 1 => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 2]
