package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0421:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = ({ val v804: Int = (7 / 0); y } / { val v918: Int = (7 + 2); 0 })
  def f2(x: Int, y: Int): Int = (h2impl((3 / 7), y) - x)
  def f3(x: Int, y: Int): Int = (((7 match { case 0 => 0; case 1 => 0; case w503 => 3 }) * 0) + h2impl((false match { case true => (-2); case false => 7 }), y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] = SafeDiv[(Tuple1[SafeDiv[7, 0]] match { case Tuple1[v804] => ((v804 == v804) match { case true => Y }) }), (Tuple1[(7 + 2)] match { case Tuple1[v918] => ((v918 == v918) match { case true => 0 }) })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[SafeDiv[3, 7], Y] - X)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (((Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w503] => 3 }) * 0) + H2[(false match { case true => (-2); case false => 7 }), Y])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (0 + H2[7, Y])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 20]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 20]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 20]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 23]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 21]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 20]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 17]
