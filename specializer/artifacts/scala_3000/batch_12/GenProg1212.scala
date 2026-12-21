package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1212:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a % h1model(1))) })
  def f1(x: Int, y: Int): Int = { val v319: Int = ((!true) match { case true => (1 / 7); case false => (0 / 3) }); ((false match { case true => (-2); case false => 3 }) match { case 0 => y; case 1 => f0(0, 1); case w211 => v319 }) }
  def f2(x: Int, y: Int): Int = (f0({ val v420: Int = (-1); 0 }, (2 match { case 0 => 1; case 1 => 0; case w749 => 1 })) / x)
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[A, H1[1]]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(![true] match { case true => SafeDiv[1, 7]; case false => SafeDiv[0, 3] })] match { case Tuple1[v319] => (Tuple1[(false match { case true => (-2); case false => 3 })] match { case Tuple1[0] => Y; case Tuple1[1] => F0[H1, 0, 1]; case Tuple1[w211] => v319 }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[F0[H1, (Tuple1[(-1)] match { case Tuple1[v420] => ((v420 == v420) match { case true => 0 }) }), (Tuple1[2] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w749] => 1 })], X]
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
