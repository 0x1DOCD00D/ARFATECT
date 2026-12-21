package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2008:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = (-2)
  def f2(x: Int, y: Int): Int = { val v892: Int = ((1 < 2) match { case true => { val v581: Int = 0; 0 }; case false => y }); 0 }
  def f3(x: Int, y: Int): Int = h2impl((x - h2impl(0, 7)), x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] = (-2)
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((1 < 2) match { case true => (Tuple1[0] match { case Tuple1[v581] => ((v581 == v581) match { case true => 0 }) }); case false => Y })] match { case Tuple1[v892] => 0 }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(X - H2[0, 7]), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(2 - H2[0, 7]), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 19]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 21]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 25]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 25]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 25]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 25]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 25]
