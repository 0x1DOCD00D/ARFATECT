package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1578:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (((7 != 1) || (!false)) match { case true => (y - h1model(2)); case false => f0(y, ((-2) / (-2))) })
  def f2(x: Int, y: Int): Int = h2impl(x, (0 match { case 0 => f1(1, 0); case 1 => (2 match { case 0 => 2; case 1 => 2; case w456 => 3 }); case w176 => { val v559: Int = 7; 2 } }))
  def f3(x: Int, y: Int): Int = (((true || false) match { case true => (false match { case true => 1; case false => (-2) }); case false => y }) / ((!true) match { case true => h2impl(0, (-2)); case false => { val v788: Int = (-2); 1 } }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((7 != 1) || ![false]) match { case true => (Y - H1[2]); case false => F0[Y, SafeDiv[(-2), (-2)]] }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, (Tuple1[0] match { case Tuple1[0] => F1[H1, 1, 0]; case Tuple1[1] => (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w456] => 3 }); case Tuple1[w176] => (Tuple1[7] match { case Tuple1[v559] => ((v559 == v559) match { case true => 2 }) }) })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[((true || false) match { case true => (false match { case true => 1; case false => (-2) }); case false => Y }), (![true] match { case true => H2[0, (-2)]; case false => (Tuple1[(-2)] match { case Tuple1[v788] => ((v788 == v788) match { case true => 1 }) }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
