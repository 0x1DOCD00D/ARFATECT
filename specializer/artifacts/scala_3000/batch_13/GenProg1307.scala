package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1307:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model(0))) })
  def f1(x: Int, y: Int): Int = f0(7, y)
  def f2(x: Int, y: Int): Int = ((7 != 1) match { case true => (7 match { case 0 => { val v738: Int = (-2); 7 }; case 1 => x }); case false => 1 })
  def f3(x: Int, y: Int): Int = { val v892: Int = h2impl(x, (7 - 7)); (h2impl((-1), 2) * (0 + 1)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[0]]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, 7, Y]
  type F2[X <: Int, Y <: Int] <: Int = (7 != 1) match { case true => (7 match { case 0 => (Tuple1[(-2)] match { case Tuple1[v738] => ((v738 == v738) match { case true => 7 }) }); case 1 => X }); case false => 1 }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[X, (7 - 7)]] match { case Tuple1[v892] => ((v892 == v892) match { case true => (H2[(-1), 2] * (0 + 1)) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[2, 0]] match { case Tuple1[v892_1] => ((v892_1 == v892_1) match { case true => (H2[(-1), 2] * 1) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-5)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-5)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-5)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-5)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-5)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-5)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-5)]
