package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1430:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 * (-2)) % n)) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = f1({ val v512: Int = h1model((-2)); (true match { case true => 0; case false => 3 }) }, ((7 + 1) match { case 0 => x; case 1 => (3 match { case 0 => 2; case 1 => 2; case w865 => 0 }); case w58 => h1model(3) }))
  def f3(x: Int, y: Int): Int = f0(f2(x, h2impl(2, 7)), ((2 != 7) match { case true => f2(3, 0); case false => x }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[(0 * (-2)), N]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[(Tuple1[H1[(-2)]] match { case Tuple1[v512] => ((v512 == v512) match { case true => (true match { case true => 0; case false => 3 }) }) }), (Tuple1[(7 + 1)] match { case Tuple1[0] => X; case Tuple1[1] => (Tuple1[3] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w865] => 0 }); case Tuple1[w58] => H1[3] })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[F2[H1, X, H2[2, 7]], ((2 != 7) match { case true => F2[H1, 3, 0]; case false => X })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[2, 7]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => (Tuple1[(Tuple1[H1[(-2)]] match { case Tuple1[v512_2] => ((v512_2 == v512_2) match { case true => 0 }) })] match { case Tuple1[x_3] => (Tuple1[H1[3]] match { case Tuple1[y_4] => ((y_4 == y_4) match { case true => y_4 }) }) }) }) })] match { case Tuple1[n_8] => (Tuple1[(Tuple1[(Tuple1[H1[(-2)]] match { case Tuple1[v512_5] => ((v512_5 == v512_5) match { case true => 0 }) })] match { case Tuple1[x_6] => (Tuple1[H1[3]] match { case Tuple1[y_7] => ((y_7 == y_7) match { case true => y_7 }) }) })] match { case Tuple1[a_9] => ((n_8 <= 0) match { case true => a_9; case false => Resf0_0[(n_8 - 1), SafeMod[0, n_8]] }) }) }
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), SafeMod[0, N]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 0]
