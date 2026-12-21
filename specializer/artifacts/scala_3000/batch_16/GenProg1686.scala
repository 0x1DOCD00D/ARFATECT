package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1686:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => (-2); case 1 => (true match { case true => 0; case false => 2 }); case w563 => (0 + 0) })) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = f1(((2 <= 0) match { case true => (3 % 0); case false => h2impl(1, 7) }), ((7 == 1) match { case true => (true match { case true => 3; case false => (-2) }); case false => (7 match { case 0 => (-1); case 1 => (-2); case w272 => 0 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[0] => (-2); case Tuple1[1] => (true match { case true => 0; case false => 2 }); case Tuple1[w563] => (0 + 0) })] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[((2 <= 0) match { case true => SafeMod[3, 0]; case false => H2[1, 7] }), ((7 == 1) match { case true => (true match { case true => 3; case false => (-2) }); case false => (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => (-2); case Tuple1[w272] => 0 }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[1, 7]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => 3 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 3]
