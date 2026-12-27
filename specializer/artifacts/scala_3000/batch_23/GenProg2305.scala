package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2305:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (((-1) <= (true match { case true => (-2); case false => (-2) })) match { case true => y; case false => { val v421: Int = (false match { case true => (-2); case false => (-2) }); v421 } })
  def f2(x: Int, y: Int): Int = { val v170: Int = f1((0 - (-1)), 7); v170 }
  def f3(x: Int, y: Int): Int = ((((-1) / 7) == 0) match { case true => ((0 * 0) match { case 0 => y; case 1 => f0((-2), (-2)) }); case false => (1 / x) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = ((-1) <= (true match { case true => (-2); case false => (-2) })) match { case true => Y; case false => (Tuple1[(false match { case true => (-2); case false => (-2) })] match { case Tuple1[v421] => v421 }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[F1[(0 - (-1)), 7]] match { case Tuple1[v170] => ((v170 == v170) match { case true => v170 }) }
  type F3[X <: Int, Y <: Int] <: Int = (SafeDiv[(-1), 7] == 0) match { case true => ((0 * 0) match { case 0 => Y; case 1 => F0[(-2), (-2)] }); case false => SafeDiv[1, X] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
