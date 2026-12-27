package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0603:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 match { case 0 => 0; case 1 => (-1); case w455 => 3 }) / { val v547: Int = 0; (-1) })) })
  def f1(x: Int, y: Int): Int = ((f0((-1), 1) != { val v670: Int = 0; (-1) }) match { case true => (-2); case false => (y match { case 0 => f0(0, 3); case 1 => 0; case w552 => w552 }) })
  def f2(x: Int, y: Int): Int = ((!(false || false)) match { case true => y; case false => ((0 / (-2)) % y) })
  def f3(x: Int, y: Int): Int = h2impl(y, y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w455] => 3 }), (Tuple1[0] match { case Tuple1[v547] => ((v547 == v547) match { case true => (-1) }) })]] }
  type F1[X <: Int, Y <: Int] <: Int = (F0[(-1), 1] != (Tuple1[0] match { case Tuple1[v670] => ((v670 == v670) match { case true => (-1) }) })) match { case true => (-2); case false => (Tuple1[Y] match { case Tuple1[0] => F0[0, 3]; case Tuple1[1] => 0; case Tuple1[w552] => w552 }) }
  type F2[X <: Int, Y <: Int] <: Int = ![(false || false)] match { case true => Y; case false => SafeMod[SafeDiv[0, (-2)], Y] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[Y, Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 8]
