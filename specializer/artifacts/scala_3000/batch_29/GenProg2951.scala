package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2951:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(7) match { case 0 => ((-2) - 3); case 1 => (2 match { case 0 => 0; case 1 => 3; case w216 => 3 }); case w122 => 0 })) })
  def f1(x: Int, y: Int): Int = ((7 <= h1model((-1))) match { case true => y; case false => (1 match { case 0 => x; case 1 => (false match { case true => 1; case false => (-1) }) }) })
  def f2(x: Int, y: Int): Int = h1model(h2impl((false match { case true => (-2); case false => 0 }), h2impl(1, 3)))
  def f3(x: Int, y: Int): Int = (((!true) match { case true => (true match { case true => (-2); case false => 0 }); case false => 0 }) * ((3 match { case 0 => 0; case 1 => (-1); case w310 => 2 }) / (-1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[7]] match { case Tuple1[0] => ((-2) - 3); case Tuple1[1] => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w216] => 3 }); case Tuple1[w122] => 0 })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (7 <= H1[(-1)]) match { case true => Y; case false => (1 match { case 0 => X; case 1 => (false match { case true => 1; case false => (-1) }) }) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[H2[(false match { case true => (-2); case false => 0 }), H2[1, 3]]]
  type F3[X <: Int, Y <: Int] = ((![true] match { case true => (true match { case true => (-2); case false => 0 }); case false => 0 }) * SafeDiv[(Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w310] => 2 }), (-1)])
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
