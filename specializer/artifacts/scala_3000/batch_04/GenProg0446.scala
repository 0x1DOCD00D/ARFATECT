package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0446:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => (7 match { case 0 => 2; case 1 => 2 }); case 1 => (1 match { case 0 => 3; case 1 => 2; case w187 => 0 }); case w395 => { val v357: Int = (-2); (-2) } })) })
  def f1(x: Int, y: Int): Int = f0(((3 <= 3) match { case true => { val v897: Int = (-2); 2 }; case false => 3 }), (-1))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[0] => (7 match { case 0 => 2; case 1 => 2 }); case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w187] => 0 }); case Tuple1[w395] => (Tuple1[(-2)] match { case Tuple1[v357] => ((v357 == v357) match { case true => (-2) }) }) })] }
  type F1[X <: Int, Y <: Int] = F0[((3 <= 3) match { case true => (Tuple1[(-2)] match { case Tuple1[v897] => ((v897 == v897) match { case true => 2 }) }); case false => 3 }), (-1)]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
