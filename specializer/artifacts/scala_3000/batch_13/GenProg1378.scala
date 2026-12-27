package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1378:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a + (7 match { case 0 => (-2); case 1 => (-1); case w421 => 0 }))) })
  def f1(x: Int, y: Int): Int = f0((((-2) != (-2)) match { case true => ((-1) + 0); case false => 2 }), x)
  def f2(x: Int, y: Int): Int = f1(x, f1((1 / 7), x))
  def f3(x: Int, y: Int): Int = (h1model(2) match { case 0 => 7; case 1 => f1(x, (false match { case true => 3; case false => 0 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (A + (Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w421] => 0 }))] }
  type F1[X <: Int, Y <: Int] = F0[(((-2) != (-2)) match { case true => ((-1) + 0); case false => 2 }), X]
  type F2[X <: Int, Y <: Int] = F1[X, F1[SafeDiv[1, 7], X]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H1[2] match { case 0 => 7; case 1 => F1[X, (false match { case true => 3; case false => 0 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = H1[2] match { case 0 => 7; case 1 => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 2]
