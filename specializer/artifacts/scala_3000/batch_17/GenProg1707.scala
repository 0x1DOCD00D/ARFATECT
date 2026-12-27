package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1707:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a % h1model(0))) })
  def f1(x: Int, y: Int): Int = (((-2) == y) match { case true => h2impl(((-2) * 2), 0); case false => ((!true) match { case true => (7 * (-1)); case false => 3 }) })
  def f2(x: Int, y: Int): Int = ((((-2) * 0) != (7 + 0)) match { case true => h1model((false match { case true => (-2); case false => 2 })); case false => ((0 != 2) match { case true => y; case false => h1model((-2)) }) })
  def f3(x: Int, y: Int): Int = ((0 / f2(0, 7)) match { case 0 => y; case 1 => 2; case w959 => 0 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[A, H1[0]]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((-2) == Y) match { case true => H2[((-2) * 2), 0]; case false => (![true] match { case true => (7 * (-1)); case false => 3 }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (((-2) * 0) != (7 + 0)) match { case true => H1[(false match { case true => (-2); case false => 2 })]; case false => ((0 != 2) match { case true => Y; case false => H1[(-2)] }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[0, F2[H1, 0, 7]]] match { case Tuple1[0] => Y; case Tuple1[1] => 2; case Tuple1[w959] => 0 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[0, H1[2]]] match { case Tuple1[0] => Y; case Tuple1[1] => 2; case Tuple1[w959_1] => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 4]
