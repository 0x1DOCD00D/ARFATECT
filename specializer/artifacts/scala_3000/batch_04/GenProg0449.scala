package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0449:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) != 7) match { case true => h1model((-1)); case false => (2 match { case 0 => (-1); case 1 => (-1); case w977 => 3 }) })) })
  def f1(x: Int, y: Int): Int = ((-2) / ((0 <= 2) match { case true => x; case false => h1model(0) }))
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = f2((x * h2impl(7, 0)), { val v347: Int = (7 * 1); y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (((-1) != 7) match { case true => H1[(-1)]; case false => (Tuple1[2] match { case Tuple1[0] => (-1); case Tuple1[1] => (-1); case Tuple1[w977] => 3 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(-2), ((0 <= 2) match { case true => X; case false => H1[0] })]
  type F2[X <: Int, Y <: Int] = X
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[(X * H2[7, 0]), (Tuple1[(7 * 1)] match { case Tuple1[v347] => ((v347 == v347) match { case true => Y }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(2 * H2[7, 0])] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => x_1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-21)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 42]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 42]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 42]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 42]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 42]
