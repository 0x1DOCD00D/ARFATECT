package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0986:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ({ val v62: Int = 0; (1 match { case 0 => 3; case 1 => 1; case w914 => 0 }) } match { case 0 => y; case 1 => f0((7 match { case 0 => 3; case 1 => 1 }), x); case w105 => 7 })
  def f2(x: Int, y: Int): Int = f0(0, 0)
  def f3(x: Int, y: Int): Int = (7 + (x + y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[0] match { case Tuple1[v62] => ((v62 == v62) match { case true => (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w914] => 0 }) }) })] match { case Tuple1[0] => Y; case Tuple1[1] => F0[(7 match { case 0 => 3; case 1 => 1 }), X]; case Tuple1[w105] => 7 }
  type F2[X <: Int, Y <: Int] = F0[0, 0]
  type F3[X <: Int, Y <: Int] = (7 + (X + Y))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (7 + (2 + Y))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 8]
  val closedCheck2 = summon[F3[2, 1] =:= 10]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[1] =:= 10]
  val rtloCheck3 = summon[Resf3_0[4] =:= 13]
