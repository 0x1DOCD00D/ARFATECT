package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2648:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = h2impl({ val v240: Int = (2 % 0); { val v317: Int = 0; 0 } }, { val v810: Int = f0(0, 0); (false match { case true => (-2); case false => 1 }) })
  def f2(x: Int, y: Int): Int = (f0(h2impl(7, (-2)), (7 + (-1))) + x)
  def f3(x: Int, y: Int): Int = f0(x, h1model(f2(2, 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[SafeMod[2, 0]] match { case Tuple1[v240] => ((v240 == v240) match { case true => (Tuple1[0] match { case Tuple1[v317] => ((v317 == v317) match { case true => 0 }) }) }) }), (Tuple1[F0[0, 0]] match { case Tuple1[v810] => ((v810 == v810) match { case true => (false match { case true => (-2); case false => 1 }) }) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (F0[H2[7, (-2)], (7 + (-1))] + X)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[X, H1[F2[H2, 2, 0]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[((Tuple1[H2[7, (-2)]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 6; case false => Resf0_0[(n_1 - 1)] }) }) }) + 2)]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (-2) }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => (-2); case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-2)]
