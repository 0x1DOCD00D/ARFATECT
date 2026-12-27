package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0092:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 - (-1)) match { case 0 => (1 - 0); case 1 => (-1); case w141 => h1model((-1)) })) })
  def f1(x: Int, y: Int): Int = (y % { val v2: Int = 0; v2 })
  def f2(x: Int, y: Int): Int = ((!(2 != 1)) match { case true => { val v56: Int = y; h2impl(2, 3) }; case false => ((0 + 0) match { case 0 => (2 * (-2)); case 1 => (3 % 7); case w388 => { val v49: Int = 7; 2 } }) })
  def f3(x: Int, y: Int): Int = ((f2(0, 2) == (7 / 3)) match { case true => (f1(0, 0) / 1); case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(0 - (-1))] match { case Tuple1[0] => (1 - 0); case Tuple1[1] => (-1); case Tuple1[w141] => H1[(-1)] })] }
  type F1[X <: Int, Y <: Int] = SafeMod[Y, (Tuple1[0] match { case Tuple1[v2] => ((v2 == v2) match { case true => v2 }) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(2 != 1)] match { case true => (Tuple1[Y] match { case Tuple1[v56] => H2[2, 3] }); case false => (Tuple1[(0 + 0)] match { case Tuple1[0] => (2 * (-2)); case Tuple1[1] => SafeMod[3, 7]; case Tuple1[w388] => (Tuple1[7] match { case Tuple1[v49] => ((v49 == v49) match { case true => 2 }) }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F2[H2, 0, 2] == SafeDiv[7, 3]) match { case true => SafeDiv[F1[0, 0], 1]; case false => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
