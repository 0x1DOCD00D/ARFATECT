package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0417:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model({ val v954: Int = 2; 1 })) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = f1(((true || false) match { case true => (2 match { case 0 => 3; case 1 => 0; case w728 => (-2) }); case false => (7 * 2) }), y)
  def f3(x: Int, y: Int): Int = h1model(f2(h1model(2), (3 % 1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[2] match { case Tuple1[v954] => ((v954 == v954) match { case true => 1 }) })]] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] = F1[((true || false) match { case true => (Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w728] => (-2) }); case false => (7 * 2) }), Y]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[F2[H1[2], SafeMod[3, 1]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(Tuple1[H1[2]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => 3 }) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 6]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 6]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 6]
