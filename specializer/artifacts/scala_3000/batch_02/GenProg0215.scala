package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0215:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => a; case 1 => { val v538: Int = 1; 7 } })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = f0(((!false) match { case true => y; case false => ((-2) % 7) }), y)
  def f3(x: Int, y: Int): Int = f1(f2((2 * 3), h2impl(0, 2)), { val v179: Int = f0((-2), 1); ((-1) % 2) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (A match { case 0 => A; case 1 => (Tuple1[1] match { case Tuple1[v538] => ((v538 == v538) match { case true => 7 }) }) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = F0[(![false] match { case true => Y; case false => SafeMod[(-2), 7] }), Y]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[F2[(2 * 3), H2[0, 2]], (Tuple1[F0[(-2), 1]] match { case Tuple1[v179] => ((v179 == v179) match { case true => SafeMod[(-1), 2] }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[0, 2]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => ((y_1 <= 0) match { case true => y_1; case false => Resf0_0[(y_1 - 1), (y_1 match { case 0 => y_1; case 1 => 7 })] }) }) })] match { case Tuple1[x_2] => (-1) }
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), (A match { case 0 => A; case 1 => 7 })] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
