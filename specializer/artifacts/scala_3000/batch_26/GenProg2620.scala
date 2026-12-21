package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2620:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl((-2), 0) + h2impl((-1), 7))) })
  def f1(x: Int, y: Int): Int = f0(((0 match { case 0 => 0; case 1 => 3 }) match { case 0 => f0(2, 0); case 1 => f0((-2), 2); case w337 => f0(1, 1) }), y)
  def f2(x: Int, y: Int): Int = h2impl(f0(h1model(2), y), f0((-1), ((-1) + (-2))))
  def f3(x: Int, y: Int): Int = { val v44: Int = f2((true match { case true => (-1); case false => 2 }), y); v44 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (H2[(-2), 0] + H2[(-1), 7])] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, (Tuple1[(0 match { case 0 => 0; case 1 => 3 })] match { case Tuple1[0] => F0[H2, 2, 0]; case Tuple1[1] => F0[H2, (-2), 2]; case Tuple1[w337] => F0[H2, 1, 1] }), Y]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F0[H2, H1[2], Y], F0[H2, (-1), ((-1) + (-2))]]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[H1, H2, (true match { case true => (-1); case false => 2 }), Y]] match { case Tuple1[v44] => ((v44 == v44) match { case true => v44 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[(Tuple1[H1[2]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => Y; case false => Resf0_0[H2, (n_1 - 1), (H2[(-2), 0] + H2[(-1), 7])] }) }) }), (-3)]] match { case Tuple1[v44_2] => ((v44_2 == v44_2) match { case true => v44_2 }) }
  type Resf0_0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H2, (N - 1), (H2[(-2), 0] + H2[(-1), 7])] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-45)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-45)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-45)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-45)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-45)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-45)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-45)]
