package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1346:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl(0, 1) * a)) })
  def f1(x: Int, y: Int): Int = (((!true) match { case true => (1 - 0); case false => x }) / ((true match { case true => (-1); case false => 0 }) % (false match { case true => 7; case false => (-1) })))
  def f2(x: Int, y: Int): Int = 2
  def f3(x: Int, y: Int): Int = f0(((!true) match { case true => { val v769: Int = 0; (-2) }; case false => (-1) }), 7)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (H2[0, 1] * A)] }
  type F1[X <: Int, Y <: Int] = SafeDiv[(![true] match { case true => (1 - 0); case false => X }), SafeMod[(true match { case true => (-1); case false => 0 }), (false match { case true => 7; case false => (-1) })]]
  type F2[X <: Int, Y <: Int] = 2
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, (![true] match { case true => (Tuple1[0] match { case Tuple1[v769] => ((v769 == v769) match { case true => (-2) }) }); case false => (-1) }), 7]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
