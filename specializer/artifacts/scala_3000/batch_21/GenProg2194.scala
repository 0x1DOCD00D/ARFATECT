package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2194:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 - (-2)) + h1model((-1)))) })
  def f1(x: Int, y: Int): Int = ((h1model((-2)) <= f0((-1), 0)) match { case true => (x % x); case false => x })
  def f2(x: Int, y: Int): Int = (x / ((0 - 2) match { case 0 => h1model(0); case 1 => { val v5: Int = 7; (-1) }; case w965 => { val v489: Int = 1; 0 } }))
  def f3(x: Int, y: Int): Int = h1model({ val v860: Int = f0(0, 2); x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((0 - (-2)) + H1[(-1)])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H1[(-2)] <= F0[H1, (-1), 0]) match { case true => SafeMod[X, X]; case false => X }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[X, (Tuple1[(0 - 2)] match { case Tuple1[0] => H1[0]; case Tuple1[1] => (Tuple1[7] match { case Tuple1[v5] => ((v5 == v5) match { case true => (-1) }) }); case Tuple1[w965] => (Tuple1[1] match { case Tuple1[v489] => ((v489 == v489) match { case true => 0 }) }) })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[F0[H1, 0, 2]] match { case Tuple1[v860] => ((v860 == v860) match { case true => X }) })]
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
