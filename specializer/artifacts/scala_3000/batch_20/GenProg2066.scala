package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2066:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a * { val v524: Int = (-1); (-1) })) })
  def f1(x: Int, y: Int): Int = (0 + { val v658: Int = y; (0 * 3) })
  def f2(x: Int, y: Int): Int = (({ val v319: Int = 7; 1 } - (0 match { case 0 => (-2); case 1 => (-1); case w73 => 2 })) % f1((false match { case true => (-2); case false => 1 }), (2 match { case 0 => 0; case 1 => 7; case w970 => 0 })))
  def f3(x: Int, y: Int): Int = (((1 match { case 0 => (-2); case 1 => 0; case w332 => 7 }) <= h1model(0)) match { case true => y; case false => ((1 % 7) % (2 match { case 0 => (-1); case 1 => 1; case w946 => 2 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (A * (Tuple1[(-1)] match { case Tuple1[v524] => ((v524 == v524) match { case true => (-1) }) }))] }
  type F1[X <: Int, Y <: Int] = (0 + (Tuple1[Y] match { case Tuple1[v658] => (0 * 3) }))
  type F2[X <: Int, Y <: Int] = SafeMod[((Tuple1[7] match { case Tuple1[v319] => ((v319 == v319) match { case true => 1 }) }) - (Tuple1[0] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w73] => 2 })), F1[(false match { case true => (-2); case false => 1 }), (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w970] => 0 })]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w332] => 7 }) <= H1[0]) match { case true => Y; case false => SafeMod[SafeMod[1, 7], (Tuple1[2] match { case Tuple1[0] => (-1); case Tuple1[1] => 1; case Tuple1[w946] => 2 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (0 <= H1[0]) match { case true => Y; case false => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
