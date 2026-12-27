package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0742:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (h2impl((7 % (-1)), 1) match { case 0 => (y / f0(2, (-2))); case 1 => (f0((-2), (-2)) + (false match { case true => 7; case false => 0 })); case w510 => ((1 match { case 0 => 3; case 1 => (-1); case w543 => (-1) }) * (true match { case true => 1; case false => (-1) })) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((!false) || (2 < (-2))) match { case true => (3 + y); case false => h2impl(y, (1 match { case 0 => 2; case 1 => 7; case w401 => 0 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[SafeMod[7, (-1)], 1]] match { case Tuple1[0] => SafeDiv[Y, F0[2, (-2)]]; case Tuple1[1] => (F0[(-2), (-2)] + (false match { case true => 7; case false => 0 })); case Tuple1[w510] => ((Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w543] => (-1) }) * (true match { case true => 1; case false => (-1) })) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (![false] || (2 < (-2))) match { case true => (3 + Y); case false => H2[Y, (Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w401] => 0 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (3 + Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 4]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
