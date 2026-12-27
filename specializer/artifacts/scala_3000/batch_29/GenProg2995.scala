package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2995:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = f0(y, ((0 == (-2)) match { case true => (0 / (-1)); case false => y }))
  def f2(x: Int, y: Int): Int = ((h1model(7) - ((-2) match { case 0 => 2; case 1 => 3 })) * ((2 < (-2)) match { case true => ((-1) / 7); case false => (false match { case true => 0; case false => (-2) }) }))
  def f3(x: Int, y: Int): Int = h2impl(y, (x match { case 0 => (true match { case true => 1; case false => 1 }); case 1 => x; case w571 => x }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = F0[Y, ((0 == (-2)) match { case true => SafeDiv[0, (-1)]; case false => Y })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((H1[7] - ((-2) match { case 0 => 2; case 1 => 3 })) * ((2 < (-2)) match { case true => SafeDiv[(-1), 7]; case false => (false match { case true => 0; case false => (-2) }) }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[Y, (Tuple1[X] match { case Tuple1[0] => (true match { case true => 1; case false => 1 }); case Tuple1[1] => X; case Tuple1[w571] => X })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-8)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 10]
