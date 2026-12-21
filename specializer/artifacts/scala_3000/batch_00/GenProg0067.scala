package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0067:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(3) - h1model((-1)))) })
  def f1(x: Int, y: Int): Int = (({ val v645: Int = 3; 1 } match { case 0 => 2; case 1 => 3 }) / f0((true match { case true => 0; case false => (-1) }), (7 + 0)))
  def f2(x: Int, y: Int): Int = (h2impl(y, y) / 0)
  def f3(x: Int, y: Int): Int = { val v323: Int = ((7 * 3) match { case 0 => (7 - (-2)); case 1 => { val v353: Int = 0; 7 }; case w293 => (0 + 3) }); ((0 + 3) / y) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[3] - H1[(-1)])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[((Tuple1[3] match { case Tuple1[v645] => ((v645 == v645) match { case true => 1 }) }) match { case 0 => 2; case 1 => 3 }), F0[H1, (true match { case true => 0; case false => (-1) }), (7 + 0)]]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[H2[Y, Y], 0]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(7 * 3)] match { case Tuple1[0] => (7 - (-2)); case Tuple1[1] => (Tuple1[0] match { case Tuple1[v353] => ((v353 == v353) match { case true => 7 }) }); case Tuple1[w293] => (0 + 3) })] match { case Tuple1[v323] => SafeDiv[(0 + 3), Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[3, Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
