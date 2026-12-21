package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1888:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) < (-1)) match { case true => h1model(1); case false => (1 % 0) })) })
  def f1(x: Int, y: Int): Int = (((-1) != (7 match { case 0 => 0; case 1 => 3; case w188 => 2 })) match { case true => ((0 == 0) match { case true => ((-2) * (-1)); case false => x }); case false => x })
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = (((true || true) match { case true => f2(0, 3); case false => y }) match { case 0 => f0(y, f0(1, 2)); case 1 => 1; case w222 => (((-2) <= (-1)) match { case true => (7 / 1); case false => (true match { case true => 3; case false => 2 }) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (((-2) < (-1)) match { case true => H1[1]; case false => SafeMod[1, 0] })] }
  type F1[X <: Int, Y <: Int] <: Int = ((-1) != (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w188] => 2 })) match { case true => ((0 == 0) match { case true => ((-2) * (-1)); case false => X }); case false => X }
  type F2[X <: Int, Y <: Int] = 7
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((true || true) match { case true => F2[0, 3]; case false => Y })] match { case Tuple1[0] => F0[H1, Y, F0[H1, 1, 2]]; case Tuple1[1] => 1; case Tuple1[w222] => (((-2) <= (-1)) match { case true => SafeDiv[7, 1]; case false => (true match { case true => 3; case false => 2 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
