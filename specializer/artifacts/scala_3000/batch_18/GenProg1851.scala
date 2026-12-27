package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1851:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) + 0) - (true match { case true => 3; case false => 3 }))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (({ val v719: Int = 1; 0 } - 3) + h1model((0 match { case 0 => 1; case 1 => 0 })))
  def f3(x: Int, y: Int): Int = ((h2impl(0, 1) != y) match { case true => h2impl((7 + 1), (false match { case true => 3; case false => 0 })); case false => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) + 0) - (true match { case true => 3; case false => 3 }))] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (((Tuple1[1] match { case Tuple1[v719] => ((v719 == v719) match { case true => 0 }) }) - 3) + H1[(0 match { case 0 => 1; case 1 => 0 })])
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H2[0, 1] != Y) match { case true => H2[(7 + 1), (false match { case true => 3; case false => 0 })]; case false => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (H2[0, 1] != Y) match { case true => H2[8, 0]; case false => 3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 24]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 24]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 24]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 24]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 24]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 24]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 24]
