package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0703:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(1) match { case 0 => h2impl(0, 1); case 1 => { val v395: Int = 7; 0 }; case w45 => h2impl(2, 3) })) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ((0 * f0(3, 1)) - { val v738: Int = 0; (7 match { case 0 => (-1); case 1 => (-1); case w657 => 3 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), (Tuple1[H1[1]] match { case Tuple1[0] => H2[0, 1]; case Tuple1[1] => (Tuple1[7] match { case Tuple1[v395] => ((v395 == v395) match { case true => 0 }) }); case Tuple1[w45] => H2[2, 3] })] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((0 * F0[H1, H2, 3, 1]) - (Tuple1[0] match { case Tuple1[v738] => ((v738 == v738) match { case true => (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => (-1); case Tuple1[w657] => 3 }) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((0 * (Tuple1[(Tuple1[H1[1]] match { case Tuple1[0] => H2[0, 1]; case Tuple1[1] => 0; case Tuple1[w45_1] => H2[2, 3] })] match { case Tuple1[a_2] => (Tuple1[(Tuple1[H1[1]] match { case Tuple1[0] => H2[0, 1]; case Tuple1[1] => 0; case Tuple1[w45_3] => H2[2, 3] })] match { case Tuple1[a_4] => (Tuple1[(Tuple1[H1[1]] match { case Tuple1[0] => H2[0, 1]; case Tuple1[1] => 0; case Tuple1[w45_5] => H2[2, 3] })] match { case Tuple1[a_6] => a_6 }) }) })) - 3)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-3)]
