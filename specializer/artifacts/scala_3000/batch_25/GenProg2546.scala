package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2546:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = (({ val v444: Int = 0; 0 } <= (2 * 0)) match { case true => x; case false => { val v732: Int = { val v323: Int = 0; 0 }; x } })
  def f2(x: Int, y: Int): Int = h2impl((x / (1 + 2)), 7)
  def f3(x: Int, y: Int): Int = (false match { case true => 1; case false => ((2 % (-2)) match { case 0 => f0(3, 0); case 1 => h1model(0); case w511 => (0 match { case 0 => 1; case 1 => 0; case w360 => 1 }) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[X <: Int, Y <: Int] <: Int = ((Tuple1[0] match { case Tuple1[v444] => ((v444 == v444) match { case true => 0 }) }) <= (2 * 0)) match { case true => X; case false => (Tuple1[(Tuple1[0] match { case Tuple1[v323] => ((v323 == v323) match { case true => 0 }) })] match { case Tuple1[v732] => X }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[SafeDiv[X, (1 + 2)], 7]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = false match { case true => 1; case false => (Tuple1[SafeMod[2, (-2)]] match { case Tuple1[0] => F0[3, 0]; case Tuple1[1] => H1[0]; case Tuple1[w511] => (Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w360] => 1 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
