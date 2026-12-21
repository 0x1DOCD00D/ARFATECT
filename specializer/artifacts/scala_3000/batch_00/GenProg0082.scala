package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0082:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model(2))) })
  def f1(x: Int, y: Int): Int = 2
  def f2(x: Int, y: Int): Int = (1 match { case 0 => h1model(f1(2, 0)); case 1 => 0 })
  def f3(x: Int, y: Int): Int = { val v158: Int = f0((7 match { case 0 => 0; case 1 => 2; case w75 => 7 }), (false match { case true => 0; case false => 0 })); v158 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[2]]] }
  type F1[X <: Int, Y <: Int] = 2
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = 1 match { case 0 => H1[F1[2, 0]]; case 1 => 0 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1, (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w75] => 7 }), (false match { case true => 0; case false => 0 })]] match { case Tuple1[v158] => ((v158 == v158) match { case true => v158 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[H1[2]]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[H1[2]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[H1[2]]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[H1[2]]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => (Tuple1[H1[H1[2]]] match { case Tuple1[a_5] => ((a_5 == a_5) match { case true => (Tuple1[H1[H1[2]]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H1[H1[2]]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => a_7 }) }) }) }) }) }) }) }) }) }) }) }) }) })] match { case Tuple1[v158_8] => v158_8 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
