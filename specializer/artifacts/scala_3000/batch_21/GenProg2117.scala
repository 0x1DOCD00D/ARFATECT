package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2117:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v138: Int = 1; v138 }) })
  def f1(x: Int, y: Int): Int = (x match { case 0 => h2impl(((-2) match { case 0 => (-2); case 1 => (-1); case w825 => (-2) }), (-1)); case 1 => ((3 * 0) % 7) })
  def f2(x: Int, y: Int): Int = ((-1) match { case 0 => h1model((7 match { case 0 => 7; case 1 => 7 })); case 1 => (false match { case true => h1model(2); case false => (2 match { case 0 => 7; case 1 => 1; case w77 => (-1) }) }); case w852 => 1 })
  def f3(x: Int, y: Int): Int = 7

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[1] match { case Tuple1[v138] => ((v138 == v138) match { case true => v138 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = X match { case 0 => H2[(Tuple1[(-2)] match { case Tuple1[0] => (-2); case Tuple1[1] => (-1); case Tuple1[w825] => (-2) }), (-1)]; case 1 => SafeMod[(3 * 0), 7] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(-1)] match { case Tuple1[0] => H1[(7 match { case 0 => 7; case 1 => 7 })]; case Tuple1[1] => (false match { case true => H1[2]; case false => (Tuple1[2] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w77] => (-1) }) }); case Tuple1[w852] => 1 }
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
