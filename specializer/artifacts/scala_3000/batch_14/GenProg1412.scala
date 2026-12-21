package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1412:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v364: Int = 7; (-1) } match { case 0 => a; case 1 => h1model(2); case w233 => 1 })) })
  def f1(x: Int, y: Int): Int = (h2impl(2, x) / x)
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (0 - (2 * x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(Tuple1[7] match { case Tuple1[v364] => ((v364 == v364) match { case true => (-1) }) })] match { case Tuple1[0] => A; case Tuple1[1] => H1[2]; case Tuple1[w233] => 1 })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[H2[2, X], X]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = (0 - (2 * X))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-4)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-4)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-4)]
