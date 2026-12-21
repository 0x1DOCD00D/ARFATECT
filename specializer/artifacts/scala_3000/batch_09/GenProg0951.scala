package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0951:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((0 match { case 0 => 3; case 1 => 2 }))) })
  def f1(x: Int, y: Int): Int = { val v649: Int = ((1 match { case 0 => 3; case 1 => 1; case w983 => 1 }) % f0(0, 1)); (2 match { case 0 => { val v257: Int = 7; 0 }; case 1 => (0 / 0); case w940 => w940 }) }
  def f2(x: Int, y: Int): Int = (y - y)
  def f3(x: Int, y: Int): Int = f0((y - { val v836: Int = 2; (-2) }), (-2))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(0 match { case 0 => 3; case 1 => 2 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w983] => 1 }), F0[H1, 0, 1]]] match { case Tuple1[v649] => ((v649 == v649) match { case true => (Tuple1[2] match { case Tuple1[0] => (Tuple1[7] match { case Tuple1[v257] => ((v257 == v257) match { case true => 0 }) }); case Tuple1[1] => SafeDiv[0, 0]; case Tuple1[w940] => w940 }) }) }
  type F2[X <: Int, Y <: Int] = (Y - Y)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (Y - (Tuple1[2] match { case Tuple1[v836] => ((v836 == v836) match { case true => (-2) }) })), (-2)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Y - (-2))] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => (-2); case false => Resf0_0[H1, (n_1 - 1), H1[3]] }) }) }
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), H1[3]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 6]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 6]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 6]
