package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0995:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((true match { case true => (-2); case false => 0 }))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = { val v79: Int = y; { val v86: Int = x; ((-2) match { case 0 => 0; case 1 => 2; case w4 => 7 }) } }
  def f3(x: Int, y: Int): Int = ((!((-2) < 0)) match { case true => x; case false => h2impl((true match { case true => 1; case false => (-2) }), ((-2) * 2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(true match { case true => (-2); case false => 0 })]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v79] => (Tuple1[X] match { case Tuple1[v86] => (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w4] => 7 }) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![((-2) < 0)] match { case true => X; case false => H2[(true match { case true => 1; case false => (-2) }), ((-2) * 2)] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[1, (-4)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
