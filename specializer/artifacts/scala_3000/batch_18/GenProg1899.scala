package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1899:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true && false) match { case true => (7 * (-2)); case false => h1model(0) })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (((!false) match { case true => (7 * (-2)); case false => (true match { case true => 3; case false => 7 }) }) match { case 0 => y; case 1 => f1((7 % (-1)), f0(3, 0)); case w894 => y })
  def f3(x: Int, y: Int): Int = (((!true) || (true && true)) match { case true => { val v41: Int = 1; f2(1, 7) }; case false => (f2(7, 0) % (-2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((true && false) match { case true => (7 * (-2)); case false => H1[0] })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(![false] match { case true => (7 * (-2)); case false => (true match { case true => 3; case false => 7 }) })] match { case Tuple1[0] => Y; case Tuple1[1] => F1[SafeMod[7, (-1)], F0[H1, 3, 0]]; case Tuple1[w894] => Y }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (![true] || (true && true)) match { case true => (Tuple1[1] match { case Tuple1[v41] => ((v41 == v41) match { case true => F2[H1, 1, 7] }) }); case false => SafeMod[F2[H1, 7, 0], (-2)] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
