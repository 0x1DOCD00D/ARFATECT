package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2396:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false && false) match { case true => (-1); case false => h2impl(3, 3) })) })
  def f1(x: Int, y: Int): Int = (((0 match { case 0 => 0; case 1 => (-1); case w787 => 0 }) % (0 * (-1))) * h2impl(x, (0 + (-1))))
  def f2(x: Int, y: Int): Int = (f0(y, (0 / 7)) / (-2))
  def f3(x: Int, y: Int): Int = (((0 - 0) == y) match { case true => f1(2, (true match { case true => 2; case false => 0 })); case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), ((false && false) match { case true => (-1); case false => H2[3, 3] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (SafeMod[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w787] => 0 }), (0 * (-1))] * H2[X, (0 + (-1))])
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[F0[H2, Y, SafeDiv[0, 7]], (-2)]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((0 - 0) == Y) match { case true => F1[H2, 2, (true match { case true => 2; case false => 0 })]; case false => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (0 == Y) match { case true => (SafeMod[0, 0] * H2[2, (-1)]); case false => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
