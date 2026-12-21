package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0329:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!true) match { case true => 3; case false => (2 * 1) })) })
  def f1(x: Int, y: Int): Int = h1model(x)
  def f2(x: Int, y: Int): Int = f0(x, x)
  def f3(x: Int, y: Int): Int = { val v352: Int = { val v783: Int = 3; (true match { case true => 0; case false => 0 }) }; (h1model(3) - { val v958: Int = (-1); 1 }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (![true] match { case true => 3; case false => (2 * 1) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F2[X <: Int, Y <: Int] = F0[X, X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[3] match { case Tuple1[v783] => ((v783 == v783) match { case true => (true match { case true => 0; case false => 0 }) }) })] match { case Tuple1[v352] => (H1[3] - (Tuple1[(-1)] match { case Tuple1[v958] => ((v958 == v958) match { case true => 1 }) })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (H1[3] - 1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 5]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 5]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 5]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 5]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 5]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 5]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 5]
