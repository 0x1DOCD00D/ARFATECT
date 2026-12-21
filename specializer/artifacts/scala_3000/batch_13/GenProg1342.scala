package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1342:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = { val v24: Int = h1model(((-1) % 3)); 2 }
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (f1(0, 3) + f1(((-1) - (-1)), f1((-1), 3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[SafeMod[(-1), 3]]] match { case Tuple1[v24] => ((v24 == v24) match { case true => 2 }) }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F1[H1, 0, 3] + F1[H1, ((-1) - (-1)), F1[H1, (-1), 3]])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((Tuple1[H1[(-1)]] match { case Tuple1[v24_1] => ((v24_1 == v24_1) match { case true => 2 }) }) + (Tuple1[(Tuple1[H1[(-1)]] match { case Tuple1[v24_2] => ((v24_2 == v24_2) match { case true => 2 }) })] match { case Tuple1[y_3] => (Tuple1[H1[(-1)]] match { case Tuple1[v24_4] => ((v24_4 == v24_4) match { case true => 2 }) }) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 4]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 4]
