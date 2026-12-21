package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2548:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v617: Int = (1 * (-1)); { val v673: Int = (-2); 2 } }) })
  def f1(x: Int, y: Int): Int = (y + f0(((-1) / 7), 3))
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = f0((y * x), f1({ val v133: Int = (-2); 7 }, (0 + 2)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(1 * (-1))] match { case Tuple1[v617] => ((v617 == v617) match { case true => (Tuple1[(-2)] match { case Tuple1[v673] => ((v673 == v673) match { case true => 2 }) }) }) })] }
  type F1[X <: Int, Y <: Int] = (Y + F0[SafeDiv[(-1), 7], 3])
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] = F0[(Y * X), F1[(Tuple1[(-2)] match { case Tuple1[v133] => ((v133 == v133) match { case true => 7 }) }), (0 + 2)]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Y * 2)] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 5; case false => Resf0_0[(n_1 - 1)] }) }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 2; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 5]
  val closedCheck1 = summon[F3[0, 1] =:= 5]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 5]
  val rtloCheck1 = summon[Resf3_0[0] =:= 5]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
