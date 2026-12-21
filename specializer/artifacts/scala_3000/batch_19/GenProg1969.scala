package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1969:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v579: Int = 3; (-1) } / { val v684: Int = 7; 2 })) })
  def f1(x: Int, y: Int): Int = (((!true) match { case true => { val v597: Int = 3; (-1) }; case false => (true match { case true => 3; case false => (-1) }) }) + h1model(y))
  def f2(x: Int, y: Int): Int = h2impl((x - h1model(0)), 1)
  def f3(x: Int, y: Int): Int = { val v666: Int = x; h2impl((-2), { val v7: Int = 0; (-2) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(Tuple1[3] match { case Tuple1[v579] => ((v579 == v579) match { case true => (-1) }) }), (Tuple1[7] match { case Tuple1[v684] => ((v684 == v684) match { case true => 2 }) })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((![true] match { case true => (Tuple1[3] match { case Tuple1[v597] => ((v597 == v597) match { case true => (-1) }) }); case false => (true match { case true => 3; case false => (-1) }) }) + H1[Y])
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(X - H1[0]), 1]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v666] => H2[(-2), (Tuple1[0] match { case Tuple1[v7] => ((v7 == v7) match { case true => (-2) }) })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-2), (-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-4)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-4)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-4)]
