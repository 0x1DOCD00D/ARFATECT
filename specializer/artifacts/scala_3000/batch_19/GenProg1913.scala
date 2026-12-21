package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1913:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (false match { case true => x; case false => x })
  def f2(x: Int, y: Int): Int = ({ val v754: Int = y; v754 } match { case 0 => ({ val v127: Int = 1; (-1) } + { val v623: Int = 0; (-2) }); case 1 => y; case w440 => (-2) })
  def f3(x: Int, y: Int): Int = ({ val v683: Int = (1 match { case 0 => 3; case 1 => 0 }); (-2) } - h2impl(y, (0 - 7)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = false match { case true => X; case false => X }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[v754] => v754 })] match { case Tuple1[0] => ((Tuple1[1] match { case Tuple1[v127] => ((v127 == v127) match { case true => (-1) }) }) + (Tuple1[0] match { case Tuple1[v623] => ((v623 == v623) match { case true => (-2) }) })); case Tuple1[1] => Y; case Tuple1[w440] => (-2) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(1 match { case 0 => 3; case 1 => 0 })] match { case Tuple1[v683] => (-2) }) - H2[Y, (0 - 7)])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((-2) - H2[Y, (-7)])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-12)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-12)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-12)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-9)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-12)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-21)]
