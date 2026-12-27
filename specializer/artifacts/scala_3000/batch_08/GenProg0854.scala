package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0854:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a * a)) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = { val v290: Int = 7; (f1(1, (-1)) + (true match { case true => (-2); case false => 0 })) }
  def f3(x: Int, y: Int): Int = f0((x % y), (h2impl(1, 0) * ((-1) * 1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (A * A)] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[v290] => ((v290 == v290) match { case true => (F1[1, (-1)] + (true match { case true => (-2); case false => 0 })) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[SafeMod[X, Y], (H2[1, 0] * ((-1) * 1))]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeMod[2, Y]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => (Tuple1[(H2[1, 0] * (-1))] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => ((n_1 <= 0) match { case true => a_2; case false => Resf0_0[(n_1 - 1), (a_2 * a_2)] }) }) }) }) }
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), (A * A)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 81]
