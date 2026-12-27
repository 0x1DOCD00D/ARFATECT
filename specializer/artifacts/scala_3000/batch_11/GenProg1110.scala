package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1110:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(a, 3)) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = f1(f0(y, 0), ((3 < 3) match { case true => (-2); case false => y }))
  def f3(x: Int, y: Int): Int = f0(h2impl({ val v535: Int = 0; 0 }, (0 match { case 0 => (-1); case 1 => 0 })), x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[A, 3]] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[F0[H2, Y, 0], ((3 < 3) match { case true => (-2); case false => Y })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, H2[(Tuple1[0] match { case Tuple1[v535] => ((v535 == v535) match { case true => 0 }) }), (0 match { case 0 => (-1); case 1 => 0 })], X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[0, (-1)]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 2; case false => Resf0_0[H2, (n_1 - 1), H2[2, 3]] }) }) }
  type Resf0_0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H2, (N - 1), H2[A, 3]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-6)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 3]
