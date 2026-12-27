package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1185:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) < (-2)) match { case true => (-1); case false => (7 * 0) })) })
  def f1(x: Int, y: Int): Int = (((true match { case true => 1; case false => 1 }) match { case 0 => y; case 1 => ((-1) * 7); case w154 => y }) match { case 0 => (-1); case 1 => 1; case w490 => f0(x, (false match { case true => 1; case false => (-2) })) })
  def f2(x: Int, y: Int): Int = { val v366: Int = 7; (((-2) <= 7) match { case true => (true match { case true => 0; case false => 0 }); case false => v366 }) }
  def f3(x: Int, y: Int): Int = 1

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) < (-2)) match { case true => (-1); case false => (7 * 0) })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => 1; case false => 1 })] match { case Tuple1[0] => Y; case Tuple1[1] => ((-1) * 7); case Tuple1[w154] => Y })] match { case Tuple1[0] => (-1); case Tuple1[1] => 1; case Tuple1[w490] => F0[X, (false match { case true => 1; case false => (-2) })] }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[v366] => ((v366 == v366) match { case true => (((-2) <= 7) match { case true => (true match { case true => 0; case false => 0 }); case false => v366 }) }) }
  type F3[X <: Int, Y <: Int] = 1
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
