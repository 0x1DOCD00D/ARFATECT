package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0061:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => (7 * 7); case 1 => h1model(0); case w144 => n })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (f1(0, f0(0, 7)) match { case 0 => h1model(h1model(0)); case 1 => ((0 % 7) + 2); case w323 => (x + f0(0, (-1))) })
  def f3(x: Int, y: Int): Int = ({ val v657: Int = y; (2 match { case 0 => 0; case 1 => 2; case w795 => 3 }) } * y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[N] match { case Tuple1[0] => (7 * 7); case Tuple1[1] => H1[0]; case Tuple1[w144] => N })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[0, F0[H1, 0, 7]]] match { case Tuple1[0] => H1[H1[0]]; case Tuple1[1] => (SafeMod[0, 7] + 2); case Tuple1[w323] => (X + F0[H1, 0, (-1)]) }
  type F3[X <: Int, Y <: Int] = ((Tuple1[Y] match { case Tuple1[v657] => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w795] => 3 }) }) * Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (3 * Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-6)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 12]
