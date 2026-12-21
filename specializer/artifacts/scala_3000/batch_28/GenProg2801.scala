package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2801:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a / a)) })
  def f1(x: Int, y: Int): Int = h1model(x)
  def f2(x: Int, y: Int): Int = (y * 7)
  def f3(x: Int, y: Int): Int = (((7 match { case 0 => 2; case 1 => 2; case w913 => (-2) }) + ((-1) / 2)) / ({ val v168: Int = (-1); 7 } match { case 0 => f2(7, 2); case 1 => (3 - 0); case w960 => f1(2, 2) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[A, A]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F2[X <: Int, Y <: Int] = (Y * 7)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[((Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w913] => (-2) }) + SafeDiv[(-1), 2]), (Tuple1[(Tuple1[(-1)] match { case Tuple1[v168] => ((v168 == v168) match { case true => 7 }) })] match { case Tuple1[0] => F2[7, 2]; case Tuple1[1] => (3 - 0); case Tuple1[w960] => F1[H1, 2, 2] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[(-2), H1[2]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
