package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0416:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a % h2impl(0, (-1)))) })
  def f1(x: Int, y: Int): Int = f0(h2impl(0, { val v936: Int = (-2); 0 }), (-1))
  def f2(x: Int, y: Int): Int = ({ val v124: Int = h2impl((-1), (-1)); y } + (y / h2impl(0, 0)))
  def f3(x: Int, y: Int): Int = (((7 < (-1)) && true) match { case true => ({ val v673: Int = 0; 0 } + y); case false => ((3 match { case 0 => 0; case 1 => 1; case w277 => 1 }) % y) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), SafeMod[A, H2[0, (-1)]]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, H2[0, (Tuple1[(-2)] match { case Tuple1[v936] => ((v936 == v936) match { case true => 0 }) })], (-1)]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H2[(-1), (-1)]] match { case Tuple1[v124] => ((v124 == v124) match { case true => Y }) }) + SafeDiv[Y, H2[0, 0]])
  type F3[X <: Int, Y <: Int] <: Int = ((7 < (-1)) && true) match { case true => ((Tuple1[0] match { case Tuple1[v673] => ((v673 == v673) match { case true => 0 }) }) + Y); case false => SafeMod[(Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w277] => 1 }), Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[1, Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
