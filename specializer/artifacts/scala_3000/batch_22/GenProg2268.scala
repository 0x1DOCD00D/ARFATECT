package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2268:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v389: Int = a; (false match { case true => (-2); case false => (-1) }) }) })
  def f1(x: Int, y: Int): Int = (((false && false) && (false || true)) match { case true => ((true match { case true => 7; case false => 3 }) - 2); case false => h1model(x) })
  def f2(x: Int, y: Int): Int = ((f1((-2), 0) <= f0(7, 3)) match { case true => h1model((7 + 3)); case false => (h1model(2) match { case 0 => (0 match { case 0 => 3; case 1 => 1 }); case 1 => 7 }) })
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[A] match { case Tuple1[v389] => (false match { case true => (-2); case false => (-1) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((false && false) && (false || true)) match { case true => ((true match { case true => 7; case false => 3 }) - 2); case false => H1[X] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F1[H1, (-2), 0] <= F0[7, 3]) match { case true => H1[(7 + 3)]; case false => (H1[2] match { case 0 => (0 match { case 0 => 3; case 1 => 1 }); case 1 => 7 }) }
  type F3[X <: Int, Y <: Int] = Y
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
