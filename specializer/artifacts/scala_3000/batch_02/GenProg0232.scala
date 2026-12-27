package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0232:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v711: Int = (1 match { case 0 => 2; case 1 => 7 }); (2 * 0) }) })
  def f1(x: Int, y: Int): Int = h2impl((y * (false match { case true => 7; case false => 3 })), (((-2) <= 0) match { case true => (false match { case true => 3; case false => (-1) }); case false => f0((-1), 2) }))
  def f2(x: Int, y: Int): Int = ((h1model(3) < h1model(1)) match { case true => f0(f0(0, (-1)), (false match { case true => 2; case false => 0 })); case false => ((false && true) match { case true => (false match { case true => 0; case false => 1 }); case false => 0 }) })
  def f3(x: Int, y: Int): Int = 2

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(1 match { case 0 => 2; case 1 => 7 })] match { case Tuple1[v711] => (2 * 0) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Y * (false match { case true => 7; case false => 3 })), (((-2) <= 0) match { case true => (false match { case true => 3; case false => (-1) }); case false => F0[(-1), 2] })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H1[3] < H1[1]) match { case true => F0[F0[0, (-1)], (false match { case true => 2; case false => 0 })]; case false => ((false && true) match { case true => (false match { case true => 0; case false => 1 }); case false => 0 }) }
  type F3[X <: Int, Y <: Int] = 2
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
