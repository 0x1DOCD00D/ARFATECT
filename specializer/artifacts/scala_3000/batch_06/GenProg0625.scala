package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0625:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (x match { case 0 => (h2impl(3, 1) * (3 + (-1))); case 1 => x; case w774 => (0 - x) })
  def f2(x: Int, y: Int): Int = (((0 match { case 0 => (-2); case 1 => 3; case w474 => 1 }) - ((-1) + 7)) match { case 0 => (-2); case 1 => 2; case w253 => f0((0 * 1), 0) })
  def f3(x: Int, y: Int): Int = h2impl({ val v763: Int = y; 3 }, x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (H2[3, 1] * (3 + (-1))); case Tuple1[1] => X; case Tuple1[w774] => (0 - X) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[0] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w474] => 1 }) - ((-1) + 7))] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w253] => F0[(0 * 1), 0] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[Y] match { case Tuple1[v763] => 3 }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[3, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 10]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 9]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
