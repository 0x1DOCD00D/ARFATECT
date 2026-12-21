package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0734:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) <= 0) match { case true => h2impl((-1), (-1)); case false => { val v658: Int = 3; 2 } })) })
  def f1(x: Int, y: Int): Int = { val v316: Int = f0((true match { case true => 7; case false => 2 }), (false match { case true => 3; case false => (-2) })); h2impl((true match { case true => 0; case false => 1 }), f0(7, 3)) }
  def f2(x: Int, y: Int): Int = (((0 != 0) match { case true => h2impl(2, 3); case false => (1 * 0) }) match { case 0 => ((0 == 1) match { case true => (false match { case true => (-1); case false => 0 }); case false => x }); case 1 => x })
  def f3(x: Int, y: Int): Int = f1(({ val v857: Int = 7; (-2) } % { val v566: Int = 2; (-2) }), x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (((-1) <= 0) match { case true => H2[(-1), (-1)]; case false => (Tuple1[3] match { case Tuple1[v658] => ((v658 == v658) match { case true => 2 }) }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H2, (true match { case true => 7; case false => 2 }), (false match { case true => 3; case false => (-2) })]] match { case Tuple1[v316] => ((v316 == v316) match { case true => H2[(true match { case true => 0; case false => 1 }), F0[H2, 7, 3]] }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((0 != 0) match { case true => H2[2, 3]; case false => (1 * 0) }) match { case 0 => ((0 == 1) match { case true => (false match { case true => (-1); case false => 0 }); case false => X }); case 1 => X }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, SafeMod[(Tuple1[7] match { case Tuple1[v857] => ((v857 == v857) match { case true => (-2) }) }), (Tuple1[2] match { case Tuple1[v566] => ((v566 == v566) match { case true => (-2) }) })], X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_5] => ((a_5 == a_5) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => a_7 }) }) }) }) }) }) }) }) }) }) }) }) }) })] match { case Tuple1[v316_8] => H2[0, (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_9] => ((a_9 == a_9) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_10] => ((a_10 == a_10) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_11] => ((a_11 == a_11) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_12] => ((a_12 == a_12) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_13] => ((a_13 == a_13) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_14] => ((a_14 == a_14) match { case true => (Tuple1[H2[(-1), (-1)]] match { case Tuple1[a_15] => ((a_15 == a_15) match { case true => a_15 }) }) }) }) }) }) }) }) }) }) }) }) }) })] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 2]
