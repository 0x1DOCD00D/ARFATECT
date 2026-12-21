package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2643:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => (-1); case false => 0 }) match { case 0 => { val v441: Int = 3; 3 }; case 1 => (-2); case w265 => h1model(2) })) })
  def f1(x: Int, y: Int): Int = (f0(y, (1 match { case 0 => 0; case 1 => (-2); case w342 => (-1) })) + ((false match { case true => (-2); case false => 7 }) match { case 0 => (2 / 3); case 1 => f0(1, 3); case w509 => (3 * 1) }))
  def f2(x: Int, y: Int): Int = (((0 + 0) == (0 % (-1))) match { case true => x; case false => (y match { case 0 => y; case 1 => f1(1, 3); case w971 => { val v602: Int = (-1); (-1) } }) })
  def f3(x: Int, y: Int): Int = (-2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(false match { case true => (-1); case false => 0 })] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[v441] => ((v441 == v441) match { case true => 3 }) }); case Tuple1[1] => (-2); case Tuple1[w265] => H1[2] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F0[H1, Y, (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w342] => (-1) })] + (Tuple1[(false match { case true => (-2); case false => 7 })] match { case Tuple1[0] => SafeDiv[2, 3]; case Tuple1[1] => F0[H1, 1, 3]; case Tuple1[w509] => (3 * 1) }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((0 + 0) == SafeMod[0, (-1)]) match { case true => X; case false => (Tuple1[Y] match { case Tuple1[0] => Y; case Tuple1[1] => F1[H1, 1, 3]; case Tuple1[w971] => (Tuple1[(-1)] match { case Tuple1[v602] => ((v602 == v602) match { case true => (-1) }) }) }) }
  type F3[X <: Int, Y <: Int] = (-2)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
