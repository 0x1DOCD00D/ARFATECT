package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2082:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (1 + h1model(7))) })
  def f1(x: Int, y: Int): Int = ({ val v875: Int = (true match { case true => 7; case false => (-1) }); x } + ((3 match { case 0 => 0; case 1 => 7; case w281 => 3 }) match { case 0 => (3 + 3); case 1 => y; case w443 => (2 % 2) }))
  def f2(x: Int, y: Int): Int = (((0 - (-2)) match { case 0 => (3 match { case 0 => 0; case 1 => 0 }); case 1 => f0(7, (-2)); case w628 => (3 / 7) }) / (7 % y))
  def f3(x: Int, y: Int): Int = h1model(h1model((-1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (1 + H1[7])] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[(true match { case true => 7; case false => (-1) })] match { case Tuple1[v875] => X }) + (Tuple1[(Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w281] => 3 })] match { case Tuple1[0] => (3 + 3); case Tuple1[1] => Y; case Tuple1[w443] => SafeMod[2, 2] }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[(0 - (-2))] match { case Tuple1[0] => (3 match { case 0 => 0; case 1 => 0 }); case Tuple1[1] => F0[H1, 7, (-2)]; case Tuple1[w628] => SafeDiv[3, 7] }), SafeMod[7, Y]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[H1[(-1)]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[H1[(-1)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
