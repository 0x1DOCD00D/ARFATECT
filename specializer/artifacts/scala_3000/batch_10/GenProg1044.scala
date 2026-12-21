package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1044:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = { val v870: Int = 1; ((false match { case true => 1; case false => 3 }) match { case 0 => y; case 1 => v870; case w929 => f0((-1), (-1)) }) }
  def f2(x: Int, y: Int): Int = (h2impl((-1), (0 / (-2))) / x)
  def f3(x: Int, y: Int): Int = ((y match { case 0 => (-1); case 1 => (7 match { case 0 => 3; case 1 => 2; case w988 => 0 }) }) match { case 0 => f1(x, f0(2, 0)); case 1 => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v870] => ((v870 == v870) match { case true => (Tuple1[(false match { case true => 1; case false => 3 })] match { case Tuple1[0] => Y; case Tuple1[1] => v870; case Tuple1[w929] => F0[(-1), (-1)] }) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[H2[(-1), SafeDiv[0, (-2)]], X]
  type F3[X <: Int, Y <: Int] <: Int = (Y match { case 0 => (-1); case 1 => (Tuple1[7] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w988] => 0 }) }) match { case 0 => F1[X, F0[2, 0]]; case 1 => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y match { case 0 => (-1); case 1 => 0 }) match { case 0 => (-1); case 1 => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
