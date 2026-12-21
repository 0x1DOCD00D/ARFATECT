package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1951:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((7 % 0))) })
  def f1(x: Int, y: Int): Int = { val v810: Int = h1model(f0(1, 1)); (y match { case 0 => 3; case 1 => (7 / 2); case w66 => ((-2) match { case 0 => (-1); case 1 => 3 }) }) }
  def f2(x: Int, y: Int): Int = (((0 % (-2)) match { case 0 => (true match { case true => (-1); case false => 1 }); case 1 => (7 + 0); case w369 => 0 }) match { case 0 => (-2); case 1 => { val v834: Int = (0 / 0); { val v837: Int = 3; 1 } } })
  def f3(x: Int, y: Int): Int = (x % x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[SafeMod[7, 0]]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[F0[H1, 1, 1]]] match { case Tuple1[v810] => ((v810 == v810) match { case true => (Tuple1[Y] match { case Tuple1[0] => 3; case Tuple1[1] => SafeDiv[7, 2]; case Tuple1[w66] => ((-2) match { case 0 => (-1); case 1 => 3 }) }) }) }
  type F2[X <: Int, Y <: Int] <: Int = (Tuple1[SafeMod[0, (-2)]] match { case Tuple1[0] => (true match { case true => (-1); case false => 1 }); case Tuple1[1] => (7 + 0); case Tuple1[w369] => 0 }) match { case 0 => (-2); case 1 => (Tuple1[SafeDiv[0, 0]] match { case Tuple1[v834] => ((v834 == v834) match { case true => (Tuple1[3] match { case Tuple1[v837] => ((v837 == v837) match { case true => 1 }) }) }) }) }
  type F3[X <: Int, Y <: Int] = SafeMod[X, X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
