package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2844:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => h1model(3); case 1 => (1 - 3); case w651 => (0 * 1) })) })
  def f1(x: Int, y: Int): Int = ((!(0 <= 7)) match { case true => { val v482: Int = 3; y }; case false => ((2 * 1) + f0(0, (-2))) })
  def f2(x: Int, y: Int): Int = ((2 / (1 * 0)) match { case 0 => h2impl((2 % 0), h1model(7)); case 1 => { val v123: Int = h1model(2); { val v308: Int = 7; 3 } }; case w445 => (0 match { case 0 => 7; case 1 => ((-2) match { case 0 => (-1); case 1 => 0; case w103 => 3 }) }) })
  def f3(x: Int, y: Int): Int = (x match { case 0 => (h2impl(7, 2) % y); case 1 => ((!true) match { case true => 0; case false => h2impl((-2), 2) }); case w596 => (y * (0 match { case 0 => 7; case 1 => (-2) })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[A] match { case Tuple1[0] => H1[3]; case Tuple1[1] => (1 - 3); case Tuple1[w651] => (0 * 1) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(0 <= 7)] match { case true => (Tuple1[3] match { case Tuple1[v482] => ((v482 == v482) match { case true => Y }) }); case false => ((2 * 1) + F0[H1, 0, (-2)]) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[2, (1 * 0)]] match { case Tuple1[0] => H2[SafeMod[2, 0], H1[7]]; case Tuple1[1] => (Tuple1[H1[2]] match { case Tuple1[v123] => ((v123 == v123) match { case true => (Tuple1[7] match { case Tuple1[v308] => ((v308 == v308) match { case true => 3 }) }) }) }); case Tuple1[w445] => (0 match { case 0 => 7; case 1 => (Tuple1[(-2)] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w103] => 3 }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => SafeMod[H2[7, 2], Y]; case Tuple1[1] => (![true] match { case true => 0; case false => H2[(-2), 2] }); case Tuple1[w596] => (Y * (0 match { case 0 => 7; case 1 => (-2) })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Y * 7)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-14)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 28]
