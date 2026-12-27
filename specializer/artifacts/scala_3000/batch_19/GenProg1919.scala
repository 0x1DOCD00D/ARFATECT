package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1919:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v672: Int = a; 2 }) })
  def f1(x: Int, y: Int): Int = ((f0((-1), (-2)) != { val v839: Int = 3; 3 }) match { case true => { val v12: Int = (1 match { case 0 => 7; case 1 => 2; case w23 => 3 }); f0(0, 7) }; case false => x })
  def f2(x: Int, y: Int): Int = (((7 < 7) && (2 <= 2)) match { case true => x; case false => { val v490: Int = h1model(3); (-2) } })
  def f3(x: Int, y: Int): Int = 3

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[A] match { case Tuple1[v672] => 2 })] }
  type F1[X <: Int, Y <: Int] <: Int = (F0[(-1), (-2)] != (Tuple1[3] match { case Tuple1[v839] => ((v839 == v839) match { case true => 3 }) })) match { case true => (Tuple1[(Tuple1[1] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w23] => 3 })] match { case Tuple1[v12] => F0[0, 7] }); case false => X }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((7 < 7) && (2 <= 2)) match { case true => X; case false => (Tuple1[H1[3]] match { case Tuple1[v490] => ((v490 == v490) match { case true => (-2) }) }) }
  type F3[X <: Int, Y <: Int] = 3
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
