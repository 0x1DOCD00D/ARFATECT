package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1395:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) + (-2)) % (2 - (-1)))) })
  def f1(x: Int, y: Int): Int = (x match { case 0 => (3 match { case 0 => f0((-2), 3); case 1 => (true match { case true => (-1); case false => 3 }); case w499 => (2 match { case 0 => 0; case 1 => 1 }) }); case 1 => f0((7 - 0), (true match { case true => 0; case false => 1 })) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ((!((-1) <= 0)) match { case true => 0; case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[((-1) + (-2)), (2 - (-1))]] }
  type F1[X <: Int, Y <: Int] <: Int = X match { case 0 => (Tuple1[3] match { case Tuple1[0] => F0[(-2), 3]; case Tuple1[1] => (true match { case true => (-1); case false => 3 }); case Tuple1[w499] => (2 match { case 0 => 0; case 1 => 1 }) }); case 1 => F0[(7 - 0), (true match { case true => 0; case false => 1 })] }
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] <: Int = ![((-1) <= 0)] match { case true => 0; case false => Y }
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
