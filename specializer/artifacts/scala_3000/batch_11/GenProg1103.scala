package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1103:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = (x match { case 0 => f0({ val v316: Int = (-2); (-2) }, x); case 1 => x })
  def f2(x: Int, y: Int): Int = (h2impl(x, 0) / x)
  def f3(x: Int, y: Int): Int = (((1 / 3) - (0 + 2)) match { case 0 => ((false && false) match { case true => (1 match { case 0 => 2; case 1 => 3 }); case false => h2impl(0, (-2)) }); case 1 => 0; case w174 => ((0 match { case 0 => 3; case 1 => 0; case w213 => 2 }) * h1model((-2))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] <: Int = X match { case 0 => F0[(Tuple1[(-2)] match { case Tuple1[v316] => ((v316 == v316) match { case true => (-2) }) }), X]; case 1 => X }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[H2[X, 0], X]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(SafeDiv[1, 3] - (0 + 2))] match { case Tuple1[0] => ((false && false) match { case true => (1 match { case 0 => 2; case 1 => 3 }); case false => H2[0, (-2)] }); case Tuple1[1] => 0; case Tuple1[w174] => ((Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w213] => 2 }) * H1[(-2)]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (3 * H1[(-2)])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 3]
