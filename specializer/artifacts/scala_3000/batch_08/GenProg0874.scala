package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0874:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) == 3) match { case true => (-1); case false => ((-2) match { case 0 => 0; case 1 => 1; case w508 => 2 }) })) })
  def f1(x: Int, y: Int): Int = f0((2 match { case 0 => h1model(0); case 1 => f0(0, (-1)) }), (((-1) match { case 0 => 0; case 1 => 0; case w553 => 0 }) / (2 / 2)))
  def f2(x: Int, y: Int): Int = { val v983: Int = ((7 <= 1) match { case true => { val v523: Int = 2; 1 }; case false => x }); (f0(7, 0) + (false match { case true => 0; case false => 0 })) }
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-2) == 3) match { case true => (-1); case false => (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w508] => 2 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[(2 match { case 0 => H1[0]; case 1 => F0[0, (-1)] }), SafeDiv[(Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w553] => 0 }), SafeDiv[2, 2]]]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((7 <= 1) match { case true => (Tuple1[2] match { case Tuple1[v523] => ((v523 == v523) match { case true => 1 }) }); case false => X })] match { case Tuple1[v983] => (F0[7, 0] + (false match { case true => 0; case false => 0 })) }
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
