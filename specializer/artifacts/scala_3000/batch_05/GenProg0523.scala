package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0523:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 <= 0) match { case true => 1; case false => (true match { case true => 0; case false => 7 }) })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (y * h2impl({ val v968: Int = (-2); 2 }, (true match { case true => 1; case false => 3 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((0 <= 0) match { case true => 1; case false => (true match { case true => 0; case false => 7 }) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = X
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (Y * H2[(Tuple1[(-2)] match { case Tuple1[v968] => ((v968 == v968) match { case true => 2 }) }), (true match { case true => 1; case false => 3 })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (Y * H2[2, 1])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 5]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 5]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 5]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-10)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 5]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 20]
