package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0579:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 % (-2)) * h1model(7))) })
  def f1(x: Int, y: Int): Int = f0((7 - y), ((false && true) match { case true => y; case false => 3 }))
  def f2(x: Int, y: Int): Int = 3
  def f3(x: Int, y: Int): Int = { val v97: Int = { val v457: Int = (false match { case true => 7; case false => 3 }); (7 % (-2)) }; f0(0, y) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (SafeMod[0, (-2)] * H1[7])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (7 - Y), ((false && true) match { case true => Y; case false => 3 })]
  type F2[X <: Int, Y <: Int] = 3
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(false match { case true => 7; case false => 3 })] match { case Tuple1[v457] => SafeMod[7, (-2)] })] match { case Tuple1[v97] => F0[H1, 0, Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
