package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2851:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(((-1) - (-2)))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = { val v592: Int = h1model((7 + 7)); f1(h2impl(1, 7), { val v428: Int = (-2); 0 }) }
  def f3(x: Int, y: Int): Int = (y match { case 0 => h1model(7); case 1 => ((0 < 0) match { case true => h1model(2); case false => (0 match { case 0 => 7; case 1 => 1; case w202 => (-1) }) }); case w124 => (true match { case true => ((-2) + 2); case false => ((-1) / 3) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[((-1) - (-2))]] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[(7 + 7)]] match { case Tuple1[v592] => ((v592 == v592) match { case true => F1[H2[1, 7], (Tuple1[(-2)] match { case Tuple1[v428] => ((v428 == v428) match { case true => 0 }) })] }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => H1[7]; case Tuple1[1] => ((0 < 0) match { case true => H1[2]; case false => (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w202] => (-1) }) }); case Tuple1[w124] => (true match { case true => ((-2) + 2); case false => SafeDiv[(-1), 3] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => H1[7]; case Tuple1[1] => 7; case Tuple1[w124_1] => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
