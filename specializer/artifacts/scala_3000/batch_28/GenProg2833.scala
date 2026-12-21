package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2833:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(((-1) match { case 0 => (-2); case 1 => 0; case w458 => 2 }))) })
  def f1(x: Int, y: Int): Int = h1model({ val v147: Int = f0(3, 3); x })
  def f2(x: Int, y: Int): Int = ((-1) % (-1))
  def f3(x: Int, y: Int): Int = h2impl(x, ({ val v277: Int = 3; 7 } + x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[(-1)] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w458] => 2 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Tuple1[F0[H1, 3, 3]] match { case Tuple1[v147] => ((v147 == v147) match { case true => X }) })]
  type F2[X <: Int, Y <: Int] = SafeMod[(-1), (-1)]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, ((Tuple1[3] match { case Tuple1[v277] => ((v277 == v277) match { case true => 7 }) }) + X)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, 9]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-9)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-7)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-3)]
