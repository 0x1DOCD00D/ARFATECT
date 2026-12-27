package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1646:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = (((true match { case true => 0; case false => 3 }) * (3 - 0)) / x)
  def f2(x: Int, y: Int): Int = (((!false) match { case true => (false match { case true => 3; case false => 7 }); case false => f1(0, 7) }) - (f1(0, (-2)) / (0 % 0)))
  def f3(x: Int, y: Int): Int = ((!(1 <= (-1))) match { case true => ((true match { case true => (-1); case false => (-1) }) match { case 0 => (2 + 0); case 1 => ((-1) match { case 0 => 2; case 1 => (-2); case w142 => 0 }); case w272 => (true match { case true => 3; case false => 0 }) }); case false => ((-2) match { case 0 => (7 / (-1)); case 1 => y; case w800 => x }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[X <: Int, Y <: Int] = SafeDiv[((true match { case true => 0; case false => 3 }) * (3 - 0)), X]
  type F2[X <: Int, Y <: Int] = ((![false] match { case true => (false match { case true => 3; case false => 7 }); case false => F1[0, 7] }) - SafeDiv[F1[0, (-2)], SafeMod[0, 0]])
  type F3[X <: Int, Y <: Int] <: Int = ![(1 <= (-1))] match { case true => (Tuple1[(true match { case true => (-1); case false => (-1) })] match { case Tuple1[0] => (2 + 0); case Tuple1[1] => (Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w142] => 0 }); case Tuple1[w272] => (true match { case true => 3; case false => 0 }) }); case false => (Tuple1[(-2)] match { case Tuple1[0] => SafeDiv[7, (-1)]; case Tuple1[1] => Y; case Tuple1[w800] => X }) }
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
