package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1034:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = (-2)
  def f2(x: Int, y: Int): Int = { val v693: Int = (h1model((-1)) % (2 match { case 0 => 7; case 1 => 3 })); v693 }
  def f3(x: Int, y: Int): Int = h2impl(x, (-1))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[X <: Int, Y <: Int] = (-2)
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[H1[(-1)], (2 match { case 0 => 7; case 1 => 3 })]] match { case Tuple1[v693] => ((v693 == v693) match { case true => v693 }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, (-1)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, (-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
