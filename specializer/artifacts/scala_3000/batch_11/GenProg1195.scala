package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1195:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (0 match { case 0 => ((-2) % 7); case 1 => (0 + 7) })) })
  def f1(x: Int, y: Int): Int = (h2impl((true match { case true => (-1); case false => (-2) }), { val v155: Int = 0; (-2) }) match { case 0 => ((false match { case true => 7; case false => 0 }) / 3); case 1 => 0; case w961 => { val v644: Int = 7; 0 } })
  def f2(x: Int, y: Int): Int = ((((-1) + 3) * y) match { case 0 => ((1 % 7) match { case 0 => f1(1, 7); case 1 => y; case w552 => (3 % 2) }); case 1 => 3 })
  def f3(x: Int, y: Int): Int = h2impl(x, f0({ val v459: Int = (-1); (-2) }, x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (0 match { case 0 => SafeMod[(-2), 7]; case 1 => (0 + 7) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[(true match { case true => (-1); case false => (-2) }), (Tuple1[0] match { case Tuple1[v155] => ((v155 == v155) match { case true => (-2) }) })]] match { case Tuple1[0] => SafeDiv[(false match { case true => 7; case false => 0 }), 3]; case Tuple1[1] => 0; case Tuple1[w961] => (Tuple1[7] match { case Tuple1[v644] => ((v644 == v644) match { case true => 0 }) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (((-1) + 3) * Y) match { case 0 => (Tuple1[SafeMod[1, 7]] match { case Tuple1[0] => F1[H2, 1, 7]; case Tuple1[1] => Y; case Tuple1[w552] => SafeMod[3, 2] }); case 1 => 3 }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, F0[(Tuple1[(-1)] match { case Tuple1[v459] => ((v459 == v459) match { case true => (-2) }) }), X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
