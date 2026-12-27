package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1398:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n * h1model(3))) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = h2impl(f1(((-1) / (-2)), x), { val v933: Int = x; h2impl(3, 3) })
  def f3(x: Int, y: Int): Int = ((0 match { case 0 => x; case 1 => (2 + (-1)); case w653 => (0 match { case 0 => 0; case 1 => 1; case w802 => 2 }) }) * f1(3, x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (N * H1[3])] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F1[SafeDiv[(-1), (-2)], X], (Tuple1[X] match { case Tuple1[v933] => H2[3, 3] })]
  type F3[X <: Int, Y <: Int] = ((Tuple1[0] match { case Tuple1[0] => X; case Tuple1[1] => (2 + (-1)); case Tuple1[w653] => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w802] => 2 }) }) * F1[3, X])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
