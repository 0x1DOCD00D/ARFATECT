package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0308:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v244: Int = { val v755: Int = 3; 7 }; a }) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((f0(7, 1) match { case 0 => ((-2) match { case 0 => (-1); case 1 => (-2); case w947 => 3 }); case 1 => ((-2) match { case 0 => 2; case 1 => 7; case w969 => 3 }) }) * { val v290: Int = ((-2) match { case 0 => 3; case 1 => (-1); case w154 => (-2) }); (0 / 3) })
  def f3(x: Int, y: Int): Int = h1model(f2(7, (-1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[3] match { case Tuple1[v755] => ((v755 == v755) match { case true => 7 }) })] match { case Tuple1[v244] => A })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = ((F0[7, 1] match { case 0 => (Tuple1[(-2)] match { case Tuple1[0] => (-1); case Tuple1[1] => (-2); case Tuple1[w947] => 3 }); case 1 => (Tuple1[(-2)] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w969] => 3 }) }) * (Tuple1[(Tuple1[(-2)] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w154] => (-2) })] match { case Tuple1[v290] => SafeDiv[0, 3] }))
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[F2[7, (-1)]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
