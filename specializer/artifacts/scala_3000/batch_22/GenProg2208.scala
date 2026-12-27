package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2208:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 3) })
  def f1(x: Int, y: Int): Int = (f0(2, (true match { case true => (-1); case false => 1 })) match { case 0 => x; case 1 => f0(y, 3) })
  def f2(x: Int, y: Int): Int = f0(h1model((1 * (-2))), ((0 match { case 0 => (-1); case 1 => 0 }) / 1))
  def f3(x: Int, y: Int): Int = (f2((true match { case true => 0; case false => 0 }), ((-1) * 7)) match { case 0 => ((!true) match { case true => x; case false => (0 match { case 0 => 1; case 1 => 3; case w682 => 2 }) }); case 1 => 0; case w809 => h2impl((3 % 7), w809) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 3] }
  type F1[X <: Int, Y <: Int] <: Int = F0[2, (true match { case true => (-1); case false => 1 })] match { case 0 => X; case 1 => F0[Y, 3] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1[(1 * (-2))], SafeDiv[(0 match { case 0 => (-1); case 1 => 0 }), 1]]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[H1, (true match { case true => 0; case false => 0 }), ((-1) * 7)]] match { case Tuple1[0] => (![true] match { case true => X; case false => (Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => 3; case Tuple1[w682] => 2 }) }); case Tuple1[1] => 0; case Tuple1[w809] => H2[SafeMod[3, 7], w809] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[(-2)]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => (-1); case false => Resf0_0[(n_1 - 1)] }) }) })] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w809_2] => H2[3, w809_2] }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 3; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 6]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 6]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 6]
