package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1710:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((7 match { case 0 => 0; case 1 => 3; case w645 => 0 }), 3)) })
  def f1(x: Int, y: Int): Int = h2impl(({ val v60: Int = 1; 3 } % (7 * 7)), { val v232: Int = (0 * 1); 0 })
  def f2(x: Int, y: Int): Int = (x + (f0((-2), 3) % (false match { case true => 3; case false => 7 })))
  def f3(x: Int, y: Int): Int = (f0(((-1) - 0), (3 match { case 0 => (-1); case 1 => 2; case w846 => 7 })) match { case 0 => y; case 1 => 0; case w730 => 0 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w645] => 0 }), 3]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[SafeMod[(Tuple1[1] match { case Tuple1[v60] => ((v60 == v60) match { case true => 3 }) }), (7 * 7)], (Tuple1[(0 * 1)] match { case Tuple1[v232] => ((v232 == v232) match { case true => 0 }) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (X + SafeMod[F0[H2, (-2), 3], (false match { case true => 3; case false => 7 })])
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H2, ((-1) - 0), (Tuple1[3] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w846] => 7 })]] match { case Tuple1[0] => Y; case Tuple1[1] => 0; case Tuple1[w730] => 0 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
