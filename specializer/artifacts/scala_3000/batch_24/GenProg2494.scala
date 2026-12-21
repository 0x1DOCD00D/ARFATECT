package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2494:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) <= 0) match { case true => (3 / 7); case false => ((-1) % 3) })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ({ val v21: Int = 0; 1 } * 3)
  def f3(x: Int, y: Int): Int = (2 * f1(x, { val v572: Int = 0; 2 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) <= 0) match { case true => SafeDiv[3, 7]; case false => SafeMod[(-1), 3] })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = ((Tuple1[0] match { case Tuple1[v21] => ((v21 == v21) match { case true => 1 }) }) * 3)
  type F3[X <: Int, Y <: Int] = (2 * F1[X, (Tuple1[0] match { case Tuple1[v572] => ((v572 == v572) match { case true => 2 }) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 4
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 4]
  val closedCheck1 = summon[F3[0, 1] =:= 4]
  val closedCheck2 = summon[F3[2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
