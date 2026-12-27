package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0970:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (2 / (true match { case true => 0; case false => 0 }))) })
  def f1(x: Int, y: Int): Int = (f0({ val v379: Int = 2; 7 }, (false match { case true => 0; case false => (-2) })) - x)
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (3 + y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[2, (true match { case true => 0; case false => 0 })]] }
  type F1[X <: Int, Y <: Int] = (F0[(Tuple1[2] match { case Tuple1[v379] => ((v379 == v379) match { case true => 7 }) }), (false match { case true => 0; case false => (-2) })] - X)
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = (3 + Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (3 + Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 4]
  val closedCheck1 = summon[F3[0, 1] =:= 4]
  val closedCheck2 = summon[F3[2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
