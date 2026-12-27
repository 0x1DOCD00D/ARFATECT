package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2622:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v825: Int = h1model((-2)); n }) })
  def f1(x: Int, y: Int): Int = (((-2) * y) match { case 0 => ((1 == 2) match { case true => (-1); case false => (false match { case true => 3; case false => (-2) }) }); case 1 => (2 match { case 0 => 2; case 1 => (2 * 2) }) })
  def f2(x: Int, y: Int): Int = ((!(2 == 0)) match { case true => ({ val v245: Int = 3; 1 } - y); case false => 0 })
  def f3(x: Int, y: Int): Int = (h1model(y) % x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[(-2)]] match { case Tuple1[v825] => ((v825 == v825) match { case true => N }) })] }
  type F1[X <: Int, Y <: Int] <: Int = ((-2) * Y) match { case 0 => ((1 == 2) match { case true => (-1); case false => (false match { case true => 3; case false => (-2) }) }); case 1 => (2 match { case 0 => 2; case 1 => (2 * 2) }) }
  type F2[X <: Int, Y <: Int] <: Int = ![(2 == 0)] match { case true => ((Tuple1[3] match { case Tuple1[v245] => ((v245 == v245) match { case true => 1 }) }) - Y); case false => 0 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H1[Y], X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[H1[Y], 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
