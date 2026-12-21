package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1421:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) match { case 0 => 2; case 1 => (-2); case w457 => (-2) }) match { case 0 => n; case 1 => a; case w862 => h2impl(0, 7) })) })
  def f1(x: Int, y: Int): Int = (y + (-2))
  def f2(x: Int, y: Int): Int = ((!(2 != (-1))) match { case true => h2impl(2, (7 * (-1))); case false => (3 * f0((-1), 3)) })
  def f3(x: Int, y: Int): Int = f2(((3 * 2) - h1model(0)), f1(((-2) match { case 0 => (-1); case 1 => (-1); case w122 => 7 }), (true match { case true => 0; case false => 3 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[(Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w457] => (-2) })] match { case Tuple1[0] => N; case Tuple1[1] => A; case Tuple1[w862] => H2[0, 7] })] }
  type F1[X <: Int, Y <: Int] = (Y + (-2))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(2 != (-1))] match { case true => H2[2, (7 * (-1))]; case false => (3 * F0[H2, (-1), 3]) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H2, ((3 * 2) - H1[0]), F1[(Tuple1[(-2)] match { case Tuple1[0] => (-1); case Tuple1[1] => (-1); case Tuple1[w122] => 7 }), (true match { case true => 0; case false => 3 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(6 - H1[0])] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => 9 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 9]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 9]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 9]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 9]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 9]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 9]
