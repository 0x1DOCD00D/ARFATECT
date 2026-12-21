package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2213:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (3 match { case 0 => a; case 1 => 0 })) })
  def f1(x: Int, y: Int): Int = (((-1) < y) match { case true => (h2impl(0, (-1)) * y); case false => ((2 == (-1)) match { case true => 0; case false => 7 }) })
  def f2(x: Int, y: Int): Int = { val v788: Int = y; (x / v788) }
  def f3(x: Int, y: Int): Int = h1model(({ val v713: Int = (-1); 0 } match { case 0 => { val v542: Int = (-2); 0 }; case 1 => ((-1) match { case 0 => 0; case 1 => 1 }); case w298 => (3 % 1) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (3 match { case 0 => A; case 1 => 0 })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((-1) < Y) match { case true => (H2[0, (-1)] * Y); case false => ((2 == (-1)) match { case true => 0; case false => 7 }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v788] => SafeDiv[X, v788] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[(Tuple1[(-1)] match { case Tuple1[v713] => ((v713 == v713) match { case true => 0 }) })] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v542] => ((v542 == v542) match { case true => 0 }) }); case Tuple1[1] => ((-1) match { case 0 => 0; case 1 => 1 }); case Tuple1[w298] => SafeMod[3, 1] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
