package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2728:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(a, h1model(1))) })
  def f1(x: Int, y: Int): Int = ((f0((-1), 0) == { val v629: Int = 7; 7 }) match { case true => f0(((-2) match { case 0 => 1; case 1 => 0; case w624 => (-2) }), { val v946: Int = 3; (-2) }); case false => (((-1) / 0) match { case 0 => f0(3, 0); case 1 => y; case w783 => x }) })
  def f2(x: Int, y: Int): Int = (y * (-1))
  def f3(x: Int, y: Int): Int = 0

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H2[A, H1[1]]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[H1, H2, (-1), 0] == (Tuple1[7] match { case Tuple1[v629] => ((v629 == v629) match { case true => 7 }) })) match { case true => F0[H1, H2, (Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w624] => (-2) }), (Tuple1[3] match { case Tuple1[v946] => ((v946 == v946) match { case true => (-2) }) })]; case false => (Tuple1[SafeDiv[(-1), 0]] match { case Tuple1[0] => F0[H1, H2, 3, 0]; case Tuple1[1] => Y; case Tuple1[w783] => X }) }
  type F2[X <: Int, Y <: Int] = (Y * (-1))
  type F3[X <: Int, Y <: Int] = 0
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
