package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2729:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((2 + 0))) })
  def f1(x: Int, y: Int): Int = f0(0, y)
  def f2(x: Int, y: Int): Int = (((true match { case true => 3; case false => 0 }) % { val v979: Int = 0; (-2) }) * f1(x, (7 match { case 0 => (-1); case 1 => 7; case w699 => 0 })))
  def f3(x: Int, y: Int): Int = (((1 + 1) + (3 * 2)) match { case 0 => ((false match { case true => 0; case false => (-2) }) match { case 0 => 7; case 1 => 3; case w601 => x }); case 1 => y; case w595 => { val v444: Int = w595; y } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(2 + 0)]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, 0, Y]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (SafeMod[(true match { case true => 3; case false => 0 }), (Tuple1[0] match { case Tuple1[v979] => ((v979 == v979) match { case true => (-2) }) })] * F1[H1, X, (Tuple1[7] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w699] => 0 })])
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((1 + 1) + (3 * 2))] match { case Tuple1[0] => (Tuple1[(false match { case true => 0; case false => (-2) })] match { case Tuple1[0] => 7; case Tuple1[1] => 3; case Tuple1[w601] => X }); case Tuple1[1] => Y; case Tuple1[w595] => (Tuple1[w595] match { case Tuple1[v444] => Y }) }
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
