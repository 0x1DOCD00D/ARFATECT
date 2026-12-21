package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2198:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = { val v323: Int = x; y }
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = { val v668: Int = f0(h1model((-2)), 0); (true match { case true => f0((-1), 0); case false => (false match { case true => (-2); case false => (-1) }) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v323] => Y }
  type F2[X <: Int, Y <: Int] = 7
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1[(-2)], 0]] match { case Tuple1[v668] => ((v668 == v668) match { case true => (true match { case true => F0[(-1), 0]; case false => (false match { case true => (-2); case false => (-1) }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[(-2)]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 0; case false => Resf0_0[(n_1 - 1)] }) }) })] match { case Tuple1[v668_2] => 0 }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => (-1); case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
