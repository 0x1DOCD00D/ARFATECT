package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2364:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 + 0) * a)) })
  def f1(x: Int, y: Int): Int = h2impl(((true match { case true => 2; case false => 7 }) - f0(3, 3)), ((2 * (-1)) match { case 0 => (-1); case 1 => y; case w891 => x }))
  def f2(x: Int, y: Int): Int = h2impl({ val v623: Int = (0 + (-1)); (0 - 1) }, f0((true match { case true => 2; case false => 1 }), { val v731: Int = 3; 0 }))
  def f3(x: Int, y: Int): Int = 1

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((7 + 0) * A)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((true match { case true => 2; case false => 7 }) - F0[3, 3]), (Tuple1[(2 * (-1))] match { case Tuple1[0] => (-1); case Tuple1[1] => Y; case Tuple1[w891] => X })]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[(0 + (-1))] match { case Tuple1[v623] => ((v623 == v623) match { case true => (0 - 1) }) }), F0[(true match { case true => 2; case false => 1 }), (Tuple1[3] match { case Tuple1[v731] => ((v731 == v731) match { case true => 0 }) })]]
  type F3[X <: Int, Y <: Int] = 1
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
