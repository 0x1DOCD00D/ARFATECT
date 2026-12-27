package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2699:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v877: Int = ((-1) / (-1)); n }) })
  def f1(x: Int, y: Int): Int = ((1 match { case 0 => x; case 1 => x }) + (((-2) <= 1) match { case true => 1; case false => (3 match { case 0 => 3; case 1 => (-1); case w679 => (-1) }) }))
  def f2(x: Int, y: Int): Int = (((-2) < (1 + (-2))) match { case true => ((7 <= (-2)) match { case true => f1(1, 1); case false => (true match { case true => 0; case false => 7 }) }); case false => ((7 * (-2)) match { case 0 => (true match { case true => 1; case false => 0 }); case 1 => 3; case w509 => ((-2) match { case 0 => 0; case 1 => 2; case w472 => 3 }) }) })
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeDiv[(-1), (-1)]] match { case Tuple1[v877] => ((v877 == v877) match { case true => N }) })] }
  type F1[X <: Int, Y <: Int] = ((1 match { case 0 => X; case 1 => X }) + (((-2) <= 1) match { case true => 1; case false => (Tuple1[3] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w679] => (-1) }) }))
  type F2[X <: Int, Y <: Int] <: Int = ((-2) < (1 + (-2))) match { case true => ((7 <= (-2)) match { case true => F1[1, 1]; case false => (true match { case true => 0; case false => 7 }) }); case false => (Tuple1[(7 * (-2))] match { case Tuple1[0] => (true match { case true => 1; case false => 0 }); case Tuple1[1] => 3; case Tuple1[w509] => (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w472] => 3 }) }) }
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
