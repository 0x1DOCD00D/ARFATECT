package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1568:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 % (-1)) - (0 * 0))) })
  def f1(x: Int, y: Int): Int = (((false match { case true => 7; case false => (-1) }) < (0 / 7)) match { case true => (h1model((-2)) match { case 0 => (3 % 0); case 1 => (3 / 1) }); case false => ((0 == 3) match { case true => h2impl(7, 1); case false => y }) })
  def f2(x: Int, y: Int): Int = ((x != x) match { case true => y; case false => ((true match { case true => 0; case false => 7 }) * 2) })
  def f3(x: Int, y: Int): Int = ((0 match { case 0 => 1; case 1 => 2; case w391 => (0 / 0) }) match { case 0 => 0; case 1 => 0; case w7 => ((2 match { case 0 => (-2); case 1 => 2; case w75 => (-1) }) + 3) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeMod[0, (-1)] - (0 * 0))] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((false match { case true => 7; case false => (-1) }) < SafeDiv[0, 7]) match { case true => (H1[(-2)] match { case 0 => SafeMod[3, 0]; case 1 => SafeDiv[3, 1] }); case false => ((0 == 3) match { case true => H2[7, 1]; case false => Y }) }
  type F2[X <: Int, Y <: Int] <: Int = (X != X) match { case true => Y; case false => ((true match { case true => 0; case false => 7 }) * 2) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => 2; case Tuple1[w391] => SafeDiv[0, 0] })] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w7] => ((Tuple1[2] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w75] => (-1) }) + 3) }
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
