package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0657:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model((-1)) - { val v562: Int = 0; (-1) })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (((!false) match { case true => ((-2) match { case 0 => 0; case 1 => 7; case w940 => (-1) }); case false => ((-1) % 7) }) match { case 0 => 1; case 1 => x; case w696 => 3 })
  def f3(x: Int, y: Int): Int = ((h2impl(1, 2) match { case 0 => x; case 1 => f2(2, 3) }) + { val v50: Int = (2 * 3); f0(3, 1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[(-1)] - (Tuple1[0] match { case Tuple1[v562] => ((v562 == v562) match { case true => (-1) }) }))] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(![false] match { case true => (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w940] => (-1) }); case false => SafeMod[(-1), 7] })] match { case Tuple1[0] => 1; case Tuple1[1] => X; case Tuple1[w696] => 3 }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((H2[1, 2] match { case 0 => X; case 1 => F2[2, 3] }) + (Tuple1[(2 * 3)] match { case Tuple1[v50] => ((v50 == v50) match { case true => F0[H1, 3, 1] }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((H2[1, 2] match { case 0 => 2; case 1 => 3 }) + (Tuple1[(H1[(-1)] - (-1))] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[(H1[(-1)] - (-1))] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[(H1[(-1)] - (-1))] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => a_3 }) }) }) }) }) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 2]
