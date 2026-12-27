package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1706:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v832: Int = 0; v832 }) })
  def f1(x: Int, y: Int): Int = ((!true) match { case true => (((-1) + (-2)) - (7 - 2)); case false => h1model(7) })
  def f2(x: Int, y: Int): Int = { val v756: Int = 0; 0 }
  def f3(x: Int, y: Int): Int = { val v261: Int = ((0 < 0) match { case true => (-2); case false => { val v239: Int = (-1); (-1) } }); y }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[0] match { case Tuple1[v832] => ((v832 == v832) match { case true => v832 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![true] match { case true => (((-1) + (-2)) - (7 - 2)); case false => H1[7] }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[v756] => ((v756 == v756) match { case true => 0 }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((0 < 0) match { case true => (-2); case false => (Tuple1[(-1)] match { case Tuple1[v239] => ((v239 == v239) match { case true => (-1) }) }) })] match { case Tuple1[v261] => Y }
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
