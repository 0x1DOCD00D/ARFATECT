package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2852:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((1 match { case 0 => f0((-2), 1); case 1 => { val v688: Int = 7; 2 }; case w192 => 3 }) * f0(y, (-1)))
  def f2(x: Int, y: Int): Int = { val v538: Int = ((false || true) match { case true => (-2); case false => ((-2) / 3) }); (h1model(3) match { case 0 => (-2); case 1 => x; case w734 => w734 }) }
  def f3(x: Int, y: Int): Int = (f2((7 match { case 0 => 2; case 1 => 0; case w754 => (-2) }), x) match { case 0 => 1; case 1 => y; case w302 => (y - 1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[1] match { case Tuple1[0] => F0[(-2), 1]; case Tuple1[1] => (Tuple1[7] match { case Tuple1[v688] => ((v688 == v688) match { case true => 2 }) }); case Tuple1[w192] => 3 }) * F0[Y, (-1)])
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((false || true) match { case true => (-2); case false => SafeDiv[(-2), 3] })] match { case Tuple1[v538] => (Tuple1[H1[3]] match { case Tuple1[0] => (-2); case Tuple1[1] => X; case Tuple1[w734] => w734 }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[H1, (Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w754] => (-2) }), X]] match { case Tuple1[0] => 1; case Tuple1[1] => Y; case Tuple1[w302] => (Y - 1) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[3]] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w734_1] => w734_1 })] match { case Tuple1[0] => 1; case Tuple1[1] => Y; case Tuple1[w302_2] => (Y - 1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 3]
