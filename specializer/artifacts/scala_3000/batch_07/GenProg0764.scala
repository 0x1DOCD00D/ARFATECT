package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0764:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n * (true match { case true => 7; case false => (-1) }))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (y match { case 0 => f1({ val v177: Int = 0; (-2) }, x); case 1 => f0(((-2) - 2), x) })
  def f3(x: Int, y: Int): Int = f1((y match { case 0 => ((-2) * 3); case 1 => 1; case w927 => x }), 2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N * (true match { case true => 7; case false => (-1) }))] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Y match { case 0 => F1[(Tuple1[0] match { case Tuple1[v177] => ((v177 == v177) match { case true => (-2) }) }), X]; case 1 => F0[((-2) - 2), X] }
  type F3[X <: Int, Y <: Int] = F1[(Tuple1[Y] match { case Tuple1[0] => ((-2) * 3); case Tuple1[1] => 1; case Tuple1[w927] => X }), 2]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[0] => (-6); case Tuple1[1] => 1; case Tuple1[w927_1] => 2 })] match { case Tuple1[x_2] => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
