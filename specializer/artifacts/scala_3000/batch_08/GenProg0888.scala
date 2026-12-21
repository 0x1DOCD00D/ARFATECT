package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0888:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 + (-1)) match { case 0 => h1model((-2)); case 1 => 1 })) })
  def f1(x: Int, y: Int): Int = (((true match { case true => 0; case false => 2 }) < f0((-1), 2)) match { case true => h1model((0 / (-1))); case false => x })
  def f2(x: Int, y: Int): Int = ((h1model(2) match { case 0 => (0 - (-1)); case 1 => x }) match { case 0 => y; case 1 => y })
  def f3(x: Int, y: Int): Int = ((f2(1, 0) == (1 match { case 0 => 7; case 1 => 0; case w798 => 1 })) match { case true => (((-1) == 2) match { case true => h1model(2); case false => (1 match { case 0 => 7; case 1 => 7; case w768 => (-2) }) }); case false => 1 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((1 + (-1)) match { case 0 => H1[(-2)]; case 1 => 1 })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true match { case true => 0; case false => 2 }) < F0[H1, (-1), 2]) match { case true => H1[SafeDiv[0, (-1)]]; case false => X }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H1[2] match { case 0 => (0 - (-1)); case 1 => X }) match { case 0 => Y; case 1 => Y }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F2[H1, 1, 0] == (Tuple1[1] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w798] => 1 })) match { case true => (((-1) == 2) match { case true => H1[2]; case false => (Tuple1[1] match { case Tuple1[0] => 7; case Tuple1[1] => 7; case Tuple1[w768] => (-2) }) }); case false => 1 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (((H1[2] match { case 0 => 1; case 1 => 1 }) match { case 0 => 0; case 1 => 0 }) == 0) match { case true => 7; case false => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 7]
