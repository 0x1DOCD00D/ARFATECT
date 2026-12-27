package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2566:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) match { case 0 => 2; case 1 => 2; case w497 => 2 }) match { case 0 => (7 - 0); case 1 => (7 + 0); case w73 => (0 * (-2)) })) })
  def f1(x: Int, y: Int): Int = h2impl(x, (-1))
  def f2(x: Int, y: Int): Int = { val v638: Int = { val v557: Int = (3 + 0); { val v24: Int = 0; 0 } }; ((true && true) match { case true => (true match { case true => 0; case false => 0 }); case false => (0 - (-2)) }) }
  def f3(x: Int, y: Int): Int = (y match { case 0 => x; case 1 => 2; case w759 => ((!false) match { case true => (false match { case true => (-2); case false => 7 }); case false => 0 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w497] => 2 })] match { case Tuple1[0] => (7 - 0); case Tuple1[1] => (7 + 0); case Tuple1[w73] => (0 * (-2)) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, (-1)]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(3 + 0)] match { case Tuple1[v557] => ((v557 == v557) match { case true => (Tuple1[0] match { case Tuple1[v24] => ((v24 == v24) match { case true => 0 }) }) }) })] match { case Tuple1[v638] => ((true && true) match { case true => (true match { case true => 0; case false => 0 }); case false => (0 - (-2)) }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => X; case Tuple1[1] => 2; case Tuple1[w759] => (![false] match { case true => (false match { case true => (-2); case false => 7 }); case false => 0 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w759_1] => 7 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
