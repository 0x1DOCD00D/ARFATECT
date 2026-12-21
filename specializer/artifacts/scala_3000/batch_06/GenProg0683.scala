package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0683:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = (f0((false match { case true => 0; case false => 3 }), (-1)) match { case 0 => 2; case 1 => y; case w299 => ((true && true) match { case true => (3 * 3); case false => (0 - 3) }) })
  def f2(x: Int, y: Int): Int = (({ val v788: Int = 2; 0 } == (0 * 1)) match { case true => y; case false => (h2impl(1, 2) % (false match { case true => 0; case false => 0 })) })
  def f3(x: Int, y: Int): Int = f1(((0 < 2) match { case true => y; case false => f1(1, (-1)) }), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[F0[(false match { case true => 0; case false => 3 }), (-1)]] match { case Tuple1[0] => 2; case Tuple1[1] => Y; case Tuple1[w299] => ((true && true) match { case true => (3 * 3); case false => (0 - 3) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[2] match { case Tuple1[v788] => ((v788 == v788) match { case true => 0 }) }) == (0 * 1)) match { case true => Y; case false => SafeMod[H2[1, 2], (false match { case true => 0; case false => 0 })] }
  type F3[X <: Int, Y <: Int] = F1[((0 < 2) match { case true => Y; case false => F1[1, (-1)] }), Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 9
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 9]
  val closedCheck1 = summon[F3[0, 1] =:= 9]
  val closedCheck2 = summon[F3[2, 1] =:= 9]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[1] =:= 9]
  val rtloCheck3 = summon[Resf3_0[4] =:= 9]
