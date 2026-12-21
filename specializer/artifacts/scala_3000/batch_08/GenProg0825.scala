package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0825:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl((-2), 0) match { case 0 => (0 / 3); case 1 => (1 + (-2)); case w442 => ((-1) + 3) })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ({ val v975: Int = (1 match { case 0 => (-2); case 1 => 0; case w856 => 3 }); 2 } + (y - 2))
  def f3(x: Int, y: Int): Int = { val v930: Int = x; f1((true match { case true => 0; case false => 3 }), (false match { case true => (-1); case false => 7 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[H2[(-2), 0]] match { case Tuple1[0] => SafeDiv[0, 3]; case Tuple1[1] => (1 + (-2)); case Tuple1[w442] => ((-1) + 3) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = ((Tuple1[(Tuple1[1] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w856] => 3 })] match { case Tuple1[v975] => 2 }) + (Y - 2))
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v930] => F1[(true match { case true => 0; case false => 3 }), (false match { case true => (-1); case false => 7 })] }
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
