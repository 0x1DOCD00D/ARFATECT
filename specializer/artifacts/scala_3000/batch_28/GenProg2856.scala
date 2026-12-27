package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2856:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (({ val v780: Int = 7; (-2) } == 0) match { case true => h2impl(x, (0 match { case 0 => 3; case 1 => 3; case w413 => 7 })); case false => x })
  def f3(x: Int, y: Int): Int = { val v312: Int = h2impl((false match { case true => 0; case false => 0 }), (7 - (-1))); ((!true) match { case true => ((-1) % 0); case false => { val v758: Int = 1; (-2) } }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[7] match { case Tuple1[v780] => ((v780 == v780) match { case true => (-2) }) }) == 0) match { case true => H2[X, (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 3; case Tuple1[w413] => 7 })]; case false => X }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[(false match { case true => 0; case false => 0 }), (7 - (-1))]] match { case Tuple1[v312] => ((v312 == v312) match { case true => (![true] match { case true => SafeMod[(-1), 0]; case false => (Tuple1[1] match { case Tuple1[v758] => ((v758 == v758) match { case true => (-2) }) }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[0, 8]] match { case Tuple1[v312_1] => ((v312_1 == v312_1) match { case true => (-2) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-2)]
