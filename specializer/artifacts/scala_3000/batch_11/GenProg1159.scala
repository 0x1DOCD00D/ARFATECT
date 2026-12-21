package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1159:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 < 0) match { case true => { val v455: Int = 1; (-2) }; case false => h2impl(2, (-2)) })) })
  def f1(x: Int, y: Int): Int = h2impl((-2), y)
  def f2(x: Int, y: Int): Int = f1(((0 match { case 0 => 2; case 1 => (-1); case w757 => 7 }) - y), { val v579: Int = (3 match { case 0 => 0; case 1 => 0; case w912 => (-1) }); x })
  def f3(x: Int, y: Int): Int = (0 - f0(h2impl(1, (-1)), x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), ((0 < 0) match { case true => (Tuple1[1] match { case Tuple1[v455] => ((v455 == v455) match { case true => (-2) }) }); case false => H2[2, (-2)] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(-2), Y]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, ((Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w757] => 7 }) - Y), (Tuple1[(Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w912] => (-1) })] match { case Tuple1[v579] => X })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (0 - F0[H2, H2[1, (-1)], X])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (0 - (Tuple1[H2[1, (-1)]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 2; case false => Resf0_0[H2, (n_1 - 1), H2[2, (-2)]] }) }) }))
  type Resf0_0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H2, (N - 1), H2[2, (-2)]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-8)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-8)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-8)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-8)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-8)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-8)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-8)]
