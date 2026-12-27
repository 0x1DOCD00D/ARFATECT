package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2605:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((x + y) match { case 0 => (y - { val v192: Int = 2; 2 }); case 1 => { val v570: Int = y; v570 }; case w994 => f0((3 + 2), (2 + 7)) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = f0((h1model(2) + (true match { case true => 3; case false => 1 })), ((true || true) match { case true => h1model(0); case false => y }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(X + Y)] match { case Tuple1[0] => (Y - (Tuple1[2] match { case Tuple1[v192] => ((v192 == v192) match { case true => 2 }) })); case Tuple1[1] => (Tuple1[Y] match { case Tuple1[v570] => v570 }); case Tuple1[w994] => F0[(3 + 2), (2 + 7)] }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[(H1[2] + (true match { case true => 3; case false => 1 })), ((true || true) match { case true => H1[0]; case false => Y })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(H1[2] + 3)] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => (Tuple1[H1[0]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => ((n_1 <= 0) match { case true => a_2; case false => Resf0_0[(n_1 - 1), a_2] }) }) }) }) }
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), A] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
