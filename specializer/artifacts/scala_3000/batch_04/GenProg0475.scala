package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0475:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = f0(f0(y, ((-2) match { case 0 => (-2); case 1 => (-1); case w28 => 2 })), (3 - x))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((7 match { case 0 => 0; case 1 => 1; case w784 => 1 }) < (2 - 3)) match { case true => f2((false match { case true => 1; case false => 2 }), h1model(1)); case false => f0((false match { case true => 0; case false => (-1) }), ((-1) match { case 0 => 1; case 1 => 7; case w804 => 0 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, F0[H1, Y, (Tuple1[(-2)] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w28] => 2 })], (3 - X)]
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w784] => 1 }) < (2 - 3)) match { case true => F2[(false match { case true => 1; case false => 2 }), H1[1]]; case false => F0[H1, (false match { case true => 0; case false => (-1) }), (Tuple1[(-1)] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w804] => 0 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
