package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0875:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 != 2) match { case true => a; case false => h1model(1) })) })
  def f1(x: Int, y: Int): Int = ((0 match { case 0 => f0((-2), (-1)); case 1 => (true match { case true => 1; case false => 0 }); case w135 => 2 }) + (-1))
  def f2(x: Int, y: Int): Int = f0((-1), x)
  def f3(x: Int, y: Int): Int = h1model(((!false) match { case true => ((-2) + 3); case false => { val v660: Int = 3; 7 } }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((7 != 2) match { case true => A; case false => H1[1] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[0] match { case Tuple1[0] => F0[H1, (-2), (-1)]; case Tuple1[1] => (true match { case true => 1; case false => 0 }); case Tuple1[w135] => 2 }) + (-1))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (-1), X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(![false] match { case true => ((-2) + 3); case false => (Tuple1[3] match { case Tuple1[v660] => ((v660 == v660) match { case true => 7 }) }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
