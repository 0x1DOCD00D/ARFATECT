package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0307:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = (({ val v308: Int = (-2); 2 } != y) match { case true => (x * { val v801: Int = 7; 1 }); case false => f0((2 / (-2)), 7) })
  def f2(x: Int, y: Int): Int = h1model((0 % (false match { case true => 7; case false => 1 })))
  def f3(x: Int, y: Int): Int = { val v604: Int = (3 * { val v784: Int = 2; 3 }); 1 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] <: Int = ((Tuple1[(-2)] match { case Tuple1[v308] => ((v308 == v308) match { case true => 2 }) }) != Y) match { case true => (X * (Tuple1[7] match { case Tuple1[v801] => ((v801 == v801) match { case true => 1 }) })); case false => F0[SafeDiv[2, (-2)], 7] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[SafeMod[0, (false match { case true => 7; case false => 1 })]]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(3 * (Tuple1[2] match { case Tuple1[v784] => ((v784 == v784) match { case true => 3 }) }))] match { case Tuple1[v604] => ((v604 == v604) match { case true => 1 }) }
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
