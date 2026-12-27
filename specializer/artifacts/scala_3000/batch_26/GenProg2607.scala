package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2607:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-1) - n)) })
  def f1(x: Int, y: Int): Int = (y + { val v955: Int = (true match { case true => 2; case false => 2 }); v955 })
  def f2(x: Int, y: Int): Int = (h1model(x) match { case 0 => ({ val v715: Int = (-2); 7 } match { case 0 => f0(7, 2); case 1 => (3 match { case 0 => 0; case 1 => 1; case w719 => 2 }); case w153 => y }); case 1 => ((0 - 7) + (true match { case true => 1; case false => (-2) })) })
  def f3(x: Int, y: Int): Int = (h2impl(h2impl(7, 1), x) / f1(f1((-1), 1), ((-1) % 7)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((-1) - N)] }
  type F1[X <: Int, Y <: Int] = (Y + (Tuple1[(true match { case true => 2; case false => 2 })] match { case Tuple1[v955] => v955 }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H1[X] match { case 0 => (Tuple1[(Tuple1[(-2)] match { case Tuple1[v715] => ((v715 == v715) match { case true => 7 }) })] match { case Tuple1[0] => F0[7, 2]; case Tuple1[1] => (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w719] => 2 }); case Tuple1[w153] => Y }); case 1 => ((0 - 7) + (true match { case true => 1; case false => (-2) })) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[H2[H2[7, 1], X], F1[F1[(-1), 1], SafeMod[(-1), 7]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeDiv[H2[H2[7, 1], 2], 1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 61]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 60]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 58]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 58]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 58]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 58]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 58]
