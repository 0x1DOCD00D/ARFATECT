package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0030:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = h1model({ val v673: Int = (2 match { case 0 => (-2); case 1 => 3; case w559 => 2 }); v673 })
  def f2(x: Int, y: Int): Int = (((7 * (-2)) <= (0 * 0)) match { case true => h1model((false match { case true => (-1); case false => 2 })); case false => (x match { case 0 => ((-1) match { case 0 => 7; case 1 => (-2); case w977 => 0 }); case 1 => 0; case w908 => 7 }) })
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[(Tuple1[2] match { case Tuple1[0] => (-2); case Tuple1[1] => 3; case Tuple1[w559] => 2 })] match { case Tuple1[v673] => v673 })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((7 * (-2)) <= (0 * 0)) match { case true => H1[(false match { case true => (-1); case false => 2 })]; case false => (Tuple1[X] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[0] => 7; case Tuple1[1] => (-2); case Tuple1[w977] => 0 }); case Tuple1[1] => 0; case Tuple1[w908] => 7 }) }
  type F3[X <: Int, Y <: Int] = Y
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
