package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2802:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ({ val v456: Int = f0(7, 1); h1model((-2)) } - { val v820: Int = x; f0(1, (-1)) })
  def f2(x: Int, y: Int): Int = ((7 / { val v582: Int = 1; 2 }) + 1)
  def f3(x: Int, y: Int): Int = ((3 == y) match { case true => ((!false) match { case true => (2 match { case 0 => 3; case 1 => 7; case w890 => (-1) }); case false => 7 }); case false => (-2) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[F0[7, 1]] match { case Tuple1[v456] => ((v456 == v456) match { case true => H1[(-2)] }) }) - (Tuple1[X] match { case Tuple1[v820] => F0[1, (-1)] }))
  type F2[X <: Int, Y <: Int] = (SafeDiv[7, (Tuple1[1] match { case Tuple1[v582] => ((v582 == v582) match { case true => 2 }) })] + 1)
  type F3[X <: Int, Y <: Int] <: Int = (3 == Y) match { case true => (![false] match { case true => (Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w890] => (-1) }); case false => 7 }); case false => (-2) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (3 == Y) match { case true => (-1); case false => (-2) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
