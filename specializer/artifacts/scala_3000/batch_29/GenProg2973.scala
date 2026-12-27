package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2973:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v214: Int = (-2); 1 }) })
  def f1(x: Int, y: Int): Int = (-1)
  def f2(x: Int, y: Int): Int = { val v402: Int = { val v817: Int = (true match { case true => (-2); case false => 0 }); y }; { val v351: Int = x; v351 } }
  def f3(x: Int, y: Int): Int = ((h2impl(2, (-1)) match { case 0 => x; case 1 => f2((-1), 0); case w963 => f2(0, (-2)) }) + 7)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(-2)] match { case Tuple1[v214] => ((v214 == v214) match { case true => 1 }) })] }
  type F1[X <: Int, Y <: Int] = (-1)
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => (-2); case false => 0 })] match { case Tuple1[v817] => Y })] match { case Tuple1[v402] => (Tuple1[X] match { case Tuple1[v351] => v351 }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H2[2, (-1)]] match { case Tuple1[0] => X; case Tuple1[1] => F2[(-1), 0]; case Tuple1[w963] => F2[0, (-2)] }) + 7)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((Tuple1[H2[2, (-1)]] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w963_1] => 0 }) + 7)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
