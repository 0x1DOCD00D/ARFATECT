package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0916:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ((f0(7, 2) == (3 * 3)) match { case true => h1model(2); case false => y })
  def f2(x: Int, y: Int): Int = ((-2) * (f1(0, 0) / (0 match { case 0 => 7; case 1 => 3; case w513 => 7 })))
  def f3(x: Int, y: Int): Int = f1((h1model((-1)) match { case 0 => h1model(2); case 1 => (1 - 0); case w701 => w701 }), (h1model(2) match { case 0 => x; case 1 => h1model(0) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[7, 2] == (3 * 3)) match { case true => H1[2]; case false => Y }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((-2) * SafeDiv[F1[H1, 0, 0], (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 3; case Tuple1[w513] => 7 })])
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, (Tuple1[H1[(-1)]] match { case Tuple1[0] => H1[2]; case Tuple1[1] => (1 - 0); case Tuple1[w701] => w701 }), (H1[2] match { case 0 => X; case 1 => H1[0] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[(-1)]] match { case Tuple1[0] => H1[2]; case Tuple1[1] => 1; case Tuple1[w701_1] => w701_1 })] match { case Tuple1[x_2] => (Tuple1[(H1[2] match { case 0 => 2; case 1 => H1[0] })] match { case Tuple1[y_3] => y_3 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
