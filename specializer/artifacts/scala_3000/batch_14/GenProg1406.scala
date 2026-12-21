package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1406:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (false match { case true => (-2); case false => n })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = ((!false) match { case true => y; case false => f1(0, x) })
  def f3(x: Int, y: Int): Int = ((h1model((-2)) <= x) match { case true => ((!false) match { case true => h2impl(3, 0); case false => (7 match { case 0 => 7; case 1 => 0; case w268 => 3 }) }); case false => 1 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (false match { case true => (-2); case false => N })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = ![false] match { case true => Y; case false => F1[0, X] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H1[(-2)] <= X) match { case true => (![false] match { case true => H2[3, 0]; case false => (Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w268] => 3 }) }); case false => 1 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (H1[(-2)] <= 2) match { case true => H2[3, 0]; case false => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 9]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 9]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 9]
