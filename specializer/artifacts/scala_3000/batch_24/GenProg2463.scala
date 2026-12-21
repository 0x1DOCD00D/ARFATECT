package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2463:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v521: Int = { val v425: Int = (-1); 0 }; 1 }) })
  def f1(x: Int, y: Int): Int = (h1model({ val v849: Int = 0; 0 }) - 7)
  def f2(x: Int, y: Int): Int = ((((-2) match { case 0 => 1; case 1 => 0; case w18 => 0 }) != y) match { case true => ((!true) match { case true => y; case false => y }); case false => (y - x) })
  def f3(x: Int, y: Int): Int = ((false match { case true => (0 + 0); case false => (false match { case true => 2; case false => 7 }) }) - y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[(-1)] match { case Tuple1[v425] => ((v425 == v425) match { case true => 0 }) })] match { case Tuple1[v521] => 1 })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[(Tuple1[0] match { case Tuple1[v849] => ((v849 == v849) match { case true => 0 }) })] - 7)
  type F2[X <: Int, Y <: Int] <: Int = ((Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w18] => 0 }) != Y) match { case true => (![true] match { case true => Y; case false => Y }); case false => (Y - X) }
  type F3[X <: Int, Y <: Int] = ((false match { case true => (0 + 0); case false => (false match { case true => 2; case false => 7 }) }) - Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (7 - Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 6]
  val closedCheck1 = summon[F3[0, 1] =:= 6]
  val closedCheck2 = summon[F3[2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
