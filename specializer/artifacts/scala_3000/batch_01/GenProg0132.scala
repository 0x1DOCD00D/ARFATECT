package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0132:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-1) match { case 0 => (7 match { case 0 => (-1); case 1 => (-2) }); case 1 => (-2); case w233 => h1model(0) })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (x + 2)
  def f3(x: Int, y: Int): Int = (x match { case 0 => ((true && true) match { case true => (true match { case true => 1; case false => 7 }); case false => y }); case 1 => ((0 match { case 0 => (-1); case 1 => 0; case w359 => 7 }) match { case 0 => f2(0, (-1)); case 1 => y; case w188 => (2 * 7) }); case w20 => f0(3, h2impl(0, 2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(-1)] match { case Tuple1[0] => (7 match { case 0 => (-1); case 1 => (-2) }); case Tuple1[1] => (-2); case Tuple1[w233] => H1[0] })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = (X + 2)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => ((true && true) match { case true => (true match { case true => 1; case false => 7 }); case false => Y }); case Tuple1[1] => (Tuple1[(Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w359] => 7 })] match { case Tuple1[0] => F2[0, (-1)]; case Tuple1[1] => Y; case Tuple1[w188] => (2 * 7) }); case Tuple1[w20] => F0[H1, 3, H2[0, 2]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[0, 2]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[0]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[0]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[0]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => a_4 }) }) }) }) }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-3)]
