package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1576:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => n; case 1 => (0 * 0) })) })
  def f1(x: Int, y: Int): Int = f0(h2impl(3, (0 match { case 0 => (-2); case 1 => 3; case w540 => (-2) })), 0)
  def f2(x: Int, y: Int): Int = (((3 - 1) match { case 0 => (3 + 1); case 1 => 0; case w39 => x }) / (x % 1))
  def f3(x: Int, y: Int): Int = { val v571: Int = y; ((3 % 7) + 3) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (A match { case 0 => N; case 1 => (0 * 0) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2[3, (Tuple1[0] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w540] => (-2) })], 0]
  type F2[X <: Int, Y <: Int] = SafeDiv[(Tuple1[(3 - 1)] match { case Tuple1[0] => (3 + 1); case Tuple1[1] => 0; case Tuple1[w39] => X }), SafeMod[X, 1]]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v571] => (SafeMod[3, 7] + 3) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 6
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 6]
  val closedCheck1 = summon[F3[0, 1] =:= 6]
  val closedCheck2 = summon[F3[2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[4] =:= 6]
