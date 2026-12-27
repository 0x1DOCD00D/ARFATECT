package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0014:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = (((true match { case true => (-2); case false => 0 }) < y) match { case true => ((1 match { case 0 => 0; case 1 => (-1) }) match { case 0 => x; case 1 => (7 % (-2)); case w759 => (false match { case true => 3; case false => 0 }) }); case false => h1model(y) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = 3

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => (-2); case false => 0 }) < Y) match { case true => (Tuple1[(1 match { case 0 => 0; case 1 => (-1) })] match { case Tuple1[0] => X; case Tuple1[1] => SafeMod[7, (-2)]; case Tuple1[w759] => (false match { case true => 3; case false => 0 }) }); case false => H1[Y] }
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] = 3
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
