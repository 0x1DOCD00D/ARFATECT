package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0396:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 3) })
  def f1(x: Int, y: Int): Int = ((2 <= 1) match { case true => x; case false => (-2) })
  def f2(x: Int, y: Int): Int = f0(((2 / 1) + (1 match { case 0 => 2; case 1 => 7; case w11 => (-2) })), { val v726: Int = (3 * 0); { val v751: Int = 1; (-1) } })
  def f3(x: Int, y: Int): Int = ((-2) match { case 0 => ((0 * 3) / h1model(2)); case 1 => (((-2) match { case 0 => 0; case 1 => 0 }) match { case 0 => { val v352: Int = (-2); 1 }; case 1 => y; case w870 => 3 }); case w404 => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 3] }
  type F1[X <: Int, Y <: Int] <: Int = (2 <= 1) match { case true => X; case false => (-2) }
  type F2[X <: Int, Y <: Int] = F0[(SafeDiv[2, 1] + (Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w11] => (-2) })), (Tuple1[(3 * 0)] match { case Tuple1[v726] => ((v726 == v726) match { case true => (Tuple1[1] match { case Tuple1[v751] => ((v751 == v751) match { case true => (-1) }) }) }) })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(-2)] match { case Tuple1[0] => SafeDiv[(0 * 3), H1[2]]; case Tuple1[1] => (Tuple1[((-2) match { case 0 => 0; case 1 => 0 })] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v352] => ((v352 == v352) match { case true => 1 }) }); case Tuple1[1] => Y; case Tuple1[w870] => 3 }); case Tuple1[w404] => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
