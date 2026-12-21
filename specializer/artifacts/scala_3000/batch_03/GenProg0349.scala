package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0349:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a % (1 / (-1)))) })
  def f1(x: Int, y: Int): Int = h2impl(2, { val v604: Int = (false match { case true => 2; case false => 1 }); (1 - (-1)) })
  def f2(x: Int, y: Int): Int = (h2impl(f0(0, 7), x) match { case 0 => 2; case 1 => y })
  def f3(x: Int, y: Int): Int = (x * { val v332: Int = 7; (7 - 3) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[A, SafeDiv[1, (-1)]]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[2, (Tuple1[(false match { case true => 2; case false => 1 })] match { case Tuple1[v604] => (1 - (-1)) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H2[F0[0, 7], X] match { case 0 => 2; case 1 => Y }
  type F3[X <: Int, Y <: Int] = (X * (Tuple1[7] match { case Tuple1[v332] => ((v332 == v332) match { case true => (7 - 3) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 8
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 8]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 8]
  val rtloCheck1 = summon[Resf3_0[0] =:= 8]
  val rtloCheck2 = summon[Resf3_0[1] =:= 8]
  val rtloCheck3 = summon[Resf3_0[4] =:= 8]
