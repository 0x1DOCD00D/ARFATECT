package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2506:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(1) + 2)) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = ((h1model((-2)) match { case 0 => 0; case 1 => (-2) }) + x)
  def f3(x: Int, y: Int): Int = (y match { case 0 => (h1model(7) % (0 * 0)); case 1 => h1model((2 match { case 0 => 2; case 1 => 0; case w359 => 1 })); case w876 => { val v121: Int = 0; { val v607: Int = 7; 7 } } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[1] + 2)] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((H1[(-2)] match { case 0 => 0; case 1 => (-2) }) + X)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => SafeMod[H1[7], (0 * 0)]; case Tuple1[1] => H1[(Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w359] => 1 })]; case Tuple1[w876] => (Tuple1[0] match { case Tuple1[v121] => ((v121 == v121) match { case true => (Tuple1[7] match { case Tuple1[v607] => ((v607 == v607) match { case true => 7 }) }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => SafeMod[H1[7], 0]; case Tuple1[1] => H1[1]; case Tuple1[w876_1] => 7 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 7]
