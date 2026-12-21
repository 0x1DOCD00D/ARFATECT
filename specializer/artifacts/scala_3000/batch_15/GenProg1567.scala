package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1567:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0(((0 match { case 0 => 7; case 1 => 1; case w489 => 0 }) % ((-1) + 0)), (x % f0(3, 1)))
  def f2(x: Int, y: Int): Int = (({ val v577: Int = 2; 3 } == (2 - 7)) match { case true => (f0((-2), 0) % y); case false => { val v406: Int = h1model((-1)); 2 } })
  def f3(x: Int, y: Int): Int = { val v262: Int = f1({ val v970: Int = (-1); 7 }, f2(7, 7)); v262 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = F0[SafeMod[(Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w489] => 0 }), ((-1) + 0)], SafeMod[X, F0[3, 1]]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[2] match { case Tuple1[v577] => ((v577 == v577) match { case true => 3 }) }) == (2 - 7)) match { case true => SafeMod[F0[(-2), 0], Y]; case false => (Tuple1[H1[(-1)]] match { case Tuple1[v406] => ((v406 == v406) match { case true => 2 }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[(Tuple1[(-1)] match { case Tuple1[v970] => ((v970 == v970) match { case true => 7 }) }), F2[H1, 7, 7]]] match { case Tuple1[v262] => ((v262 == v262) match { case true => v262 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[H1[(-1)]] match { case Tuple1[v406_1] => ((v406_1 == v406_1) match { case true => 2 }) })] match { case Tuple1[y_2] => 0 })] match { case Tuple1[v262_3] => v262_3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
