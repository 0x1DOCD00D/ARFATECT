package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0563:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = ({ val v951: Int = h2impl((-1), 0); 3 } - x)
  def f3(x: Int, y: Int): Int = f0(((true && true) match { case true => x; case false => 2 }), (((-1) <= 1) match { case true => y; case false => 1 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H2[(-1), 0]] match { case Tuple1[v951] => ((v951 == v951) match { case true => 3 }) }) - X)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, ((true && true) match { case true => X; case false => 2 }), (((-1) <= 1) match { case true => Y; case false => 1 })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[Y]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[a_1]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => a_2 }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
