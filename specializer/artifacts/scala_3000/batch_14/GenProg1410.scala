package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1410:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((1 match { case 0 => 7; case 1 => 0; case w430 => 7 }))) })
  def f1(x: Int, y: Int): Int = f0((0 % 2), y)
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (f2((true match { case true => 0; case false => 3 }), x) match { case 0 => (x - y); case 1 => 0; case w990 => (w990 - h1model((-1))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[1] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w430] => 7 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, SafeMod[0, 2], Y]
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[(true match { case true => 0; case false => 3 }), X]] match { case Tuple1[0] => (X - Y); case Tuple1[1] => 0; case Tuple1[w990] => (w990 - H1[(-1)]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (2 - H1[(-1)])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 4]
