package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1775:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v934: Int = (-2); 0 } match { case 0 => (2 match { case 0 => 2; case 1 => 0; case w848 => 0 }); case 1 => h2impl(0, 1); case w660 => 0 })) })
  def f1(x: Int, y: Int): Int = (f0(h2impl((-1), 1), (false match { case true => 0; case false => (-2) })) - (0 / 2))
  def f2(x: Int, y: Int): Int = ((2 match { case 0 => (1 % 2); case 1 => (false match { case true => 0; case false => 2 }); case w273 => ((-2) / 0) }) * (-2))
  def f3(x: Int, y: Int): Int = 7

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[(Tuple1[(-2)] match { case Tuple1[v934] => ((v934 == v934) match { case true => 0 }) })] match { case Tuple1[0] => (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w848] => 0 }); case Tuple1[1] => H2[0, 1]; case Tuple1[w660] => 0 })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (F0[H2, H2[(-1), 1], (false match { case true => 0; case false => (-2) })] - SafeDiv[0, 2])
  type F2[X <: Int, Y <: Int] = ((Tuple1[2] match { case Tuple1[0] => SafeMod[1, 2]; case Tuple1[1] => (false match { case true => 0; case false => 2 }); case Tuple1[w273] => SafeDiv[(-2), 0] }) * (-2))
  type F3[X <: Int, Y <: Int] = 7
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
