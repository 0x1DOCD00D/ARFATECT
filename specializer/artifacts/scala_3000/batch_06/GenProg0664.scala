package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0664:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = ((x <= (7 match { case 0 => (-2); case 1 => 2; case w514 => 3 })) match { case true => f2((true match { case true => 0; case false => 1 }), h1model((-1))); case false => ((true match { case true => 3; case false => 3 }) match { case 0 => 2; case 1 => 0; case w694 => 0 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] = 0
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (X <= (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 2; case Tuple1[w514] => 3 })) match { case true => F2[(true match { case true => 0; case false => 1 }), H1[(-1)]]; case false => (Tuple1[(true match { case true => 3; case false => 3 })] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w694] => 0 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[(-1)]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => 0 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
