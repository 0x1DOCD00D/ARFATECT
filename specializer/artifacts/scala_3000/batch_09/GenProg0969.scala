package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0969:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 + (-1)) match { case 0 => (0 * 0); case 1 => 2; case w859 => (false match { case true => 3; case false => 0 }) })) })
  def f1(x: Int, y: Int): Int = f0(3, h2impl(h2impl((-2), 1), y))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = (((!true) match { case true => y; case false => h2impl((-2), 0) }) * ((1 match { case 0 => 3; case 1 => 1; case w539 => 3 }) + (-1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(2 + (-1))] match { case Tuple1[0] => (0 * 0); case Tuple1[1] => 2; case Tuple1[w859] => (false match { case true => 3; case false => 0 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[3, H2[H2[(-2), 1], Y]]
  type F2[X <: Int, Y <: Int] = 0
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((![true] match { case true => Y; case false => H2[(-2), 0] }) * ((Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w539] => 3 }) + (-1)))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H2[(-2), 0] * 0)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
