package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0078:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0(2, h2impl(f0(0, 2), (7 match { case 0 => 3; case 1 => 0 })))
  def f2(x: Int, y: Int): Int = ((!((-1) <= 0)) match { case true => ({ val v841: Int = 7; (-1) } * (2 match { case 0 => 3; case 1 => (-2); case w10 => (-2) })); case false => ((2 match { case 0 => 1; case 1 => 0; case w227 => 0 }) + (-1)) })
  def f3(x: Int, y: Int): Int = h2impl(h1model((-1)), (((-1) match { case 0 => (-2); case 1 => (-2); case w676 => 3 }) % h2impl(0, 3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[2, H2[F0[0, 2], (7 match { case 0 => 3; case 1 => 0 })]]
  type F2[X <: Int, Y <: Int] <: Int = ![((-1) <= 0)] match { case true => ((Tuple1[7] match { case Tuple1[v841] => ((v841 == v841) match { case true => (-1) }) }) * (Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => (-2); case Tuple1[w10] => (-2) })); case false => ((Tuple1[2] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w227] => 0 }) + (-1)) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H1[(-1)], SafeMod[(Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w676] => 3 }), H2[0, 3]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H1[(-1)], SafeMod[3, H2[0, 3]]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-6)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-6)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-6)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-6)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-6)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-6)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-6)]
