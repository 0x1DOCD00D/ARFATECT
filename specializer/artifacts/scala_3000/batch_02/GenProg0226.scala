package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0226:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(1)) })
  def f1(x: Int, y: Int): Int = f0(((true match { case true => 0; case false => 7 }) / y), { val v953: Int = (2 + (-2)); (-1) })
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = h2impl(h2impl({ val v192: Int = 7; (-1) }, (true match { case true => 0; case false => 0 })), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[1]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, SafeDiv[(true match { case true => 0; case false => 7 }), Y], (Tuple1[(2 + (-2))] match { case Tuple1[v953] => ((v953 == v953) match { case true => (-1) }) })]
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H2[(Tuple1[7] match { case Tuple1[v192] => ((v192 == v192) match { case true => (-1) }) }), (true match { case true => 0; case false => 0 })], Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H2[(-1), 0], Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-10)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-10)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-10)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-7)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-9)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-10)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-13)]
