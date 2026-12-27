package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1388:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) * 1) / (true match { case true => 0; case false => 2 }))) })
  def f1(x: Int, y: Int): Int = (-1)
  def f2(x: Int, y: Int): Int = (h1model(x) match { case 0 => (7 match { case 0 => (false match { case true => (-1); case false => 0 }); case 1 => x; case w995 => { val v961: Int = 1; (-1) } }); case 1 => y; case w26 => ((!true) match { case true => w26; case false => 7 }) })
  def f3(x: Int, y: Int): Int = (((7 <= (-2)) || (2 <= 0)) match { case true => y; case false => h2impl((-2), (0 match { case 0 => 2; case 1 => 1 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[((-1) * 1), (true match { case true => 0; case false => 2 })]] }
  type F1[X <: Int, Y <: Int] = (-1)
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[X]] match { case Tuple1[0] => (Tuple1[7] match { case Tuple1[0] => (false match { case true => (-1); case false => 0 }); case Tuple1[1] => X; case Tuple1[w995] => (Tuple1[1] match { case Tuple1[v961] => ((v961 == v961) match { case true => (-1) }) }) }); case Tuple1[1] => Y; case Tuple1[w26] => (![true] match { case true => w26; case false => 7 }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((7 <= (-2)) || (2 <= 0)) match { case true => Y; case false => H2[(-2), (0 match { case 0 => 2; case 1 => 1 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-2), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-8)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-8)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-8)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-8)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-8)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-8)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-8)]
