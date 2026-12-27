package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1258:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v639: Int = 7; (true match { case true => 0; case false => 2 }) }) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (x match { case 0 => ({ val v106: Int = 0; 2 } match { case 0 => f1(7, 3); case 1 => { val v930: Int = 3; 0 }; case w805 => (2 - 0) }); case 1 => (y % 0); case w29 => h2impl((true match { case true => (-1); case false => 0 }), { val v724: Int = 1; 0 }) })
  def f3(x: Int, y: Int): Int = (-1)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[7] match { case Tuple1[v639] => ((v639 == v639) match { case true => (true match { case true => 0; case false => 2 }) }) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (Tuple1[(Tuple1[0] match { case Tuple1[v106] => ((v106 == v106) match { case true => 2 }) })] match { case Tuple1[0] => F1[7, 3]; case Tuple1[1] => (Tuple1[3] match { case Tuple1[v930] => ((v930 == v930) match { case true => 0 }) }); case Tuple1[w805] => (2 - 0) }); case Tuple1[1] => SafeMod[Y, 0]; case Tuple1[w29] => H2[(true match { case true => (-1); case false => 0 }), (Tuple1[1] match { case Tuple1[v724] => ((v724 == v724) match { case true => 0 }) })] }
  type F3[X <: Int, Y <: Int] = (-1)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
