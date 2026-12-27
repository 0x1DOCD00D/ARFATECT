package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1926:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((3 match { case 0 => (-1); case 1 => 0; case w795 => 3 }))) })
  def f1(x: Int, y: Int): Int = ({ val v85: Int = ((-1) * (-1)); (3 / (-2)) } + ((1 match { case 0 => 1; case 1 => 0; case w549 => 3 }) * (3 match { case 0 => 0; case 1 => 1; case w551 => 3 })))
  def f2(x: Int, y: Int): Int = ((x < 2) match { case true => y; case false => x })
  def f3(x: Int, y: Int): Int = { val v992: Int = (h2impl(3, 0) - (0 match { case 0 => 2; case 1 => (-1); case w957 => 7 })); v992 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[3] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w795] => 3 })]] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[((-1) * (-1))] match { case Tuple1[v85] => ((v85 == v85) match { case true => SafeDiv[3, (-2)] }) }) + ((Tuple1[1] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w549] => 3 }) * (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w551] => 3 })))
  type F2[X <: Int, Y <: Int] <: Int = (X < 2) match { case true => Y; case false => X }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(H2[3, 0] - (Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w957] => 7 }))] match { case Tuple1[v992] => ((v992 == v992) match { case true => v992 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(H2[3, 0] - 2)] match { case Tuple1[v992_1] => ((v992_1 == v992_1) match { case true => v992_1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
