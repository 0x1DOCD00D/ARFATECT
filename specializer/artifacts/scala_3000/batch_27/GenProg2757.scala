package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2757:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!true) match { case true => ((-2) match { case 0 => 7; case 1 => 0; case w301 => 0 }); case false => h1model(0) })) })
  def f1(x: Int, y: Int): Int = h2impl(x, f0(f0((-2), 0), y))
  def f2(x: Int, y: Int): Int = (((false && false) match { case true => y; case false => 0 }) match { case 0 => x; case 1 => ((7 match { case 0 => 3; case 1 => 2 }) % ((-2) + 2)); case w838 => h2impl(f1(7, 0), 0) })
  def f3(x: Int, y: Int): Int = { val v497: Int = h2impl(x, (false match { case true => 0; case false => (-2) })); (((-2) == 1) match { case true => x; case false => y }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (![true] match { case true => (Tuple1[(-2)] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w301] => 0 }); case false => H1[0] })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, F0[H1, F0[H1, (-2), 0], Y]]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((false && false) match { case true => Y; case false => 0 })] match { case Tuple1[0] => X; case Tuple1[1] => SafeMod[(7 match { case 0 => 3; case 1 => 2 }), ((-2) + 2)]; case Tuple1[w838] => H2[F1[H1, H2, 7, 0], 0] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[X, (false match { case true => 0; case false => (-2) })]] match { case Tuple1[v497] => ((v497 == v497) match { case true => (((-2) == 1) match { case true => X; case false => Y }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[2, (-2)]] match { case Tuple1[v497_1] => ((v497_1 == v497_1) match { case true => Y }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
