package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2717:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v23: Int = (1 * 2); (false match { case true => (-1); case false => (-1) }) }) })
  def f1(x: Int, y: Int): Int = (({ val v898: Int = 3; (-1) } - y) + { val v287: Int = y; { val v650: Int = (-1); 3 } })
  def f2(x: Int, y: Int): Int = (true match { case true => 7; case false => ((true match { case true => 2; case false => 1 }) - x) })
  def f3(x: Int, y: Int): Int = (((false || true) || true) match { case true => h1model(x); case false => (f2(1, 0) + (0 / 2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(1 * 2)] match { case Tuple1[v23] => ((v23 == v23) match { case true => (false match { case true => (-1); case false => (-1) }) }) })] }
  type F1[X <: Int, Y <: Int] = (((Tuple1[3] match { case Tuple1[v898] => ((v898 == v898) match { case true => (-1) }) }) - Y) + (Tuple1[Y] match { case Tuple1[v287] => (Tuple1[(-1)] match { case Tuple1[v650] => ((v650 == v650) match { case true => 3 }) }) }))
  type F2[X <: Int, Y <: Int] <: Int = true match { case true => 7; case false => ((true match { case true => 2; case false => 1 }) - X) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((false || true) || true) match { case true => H1[X]; case false => (F2[1, 0] + SafeDiv[0, 2]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
