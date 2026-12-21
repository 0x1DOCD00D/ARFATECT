package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1942:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((0 match { case 0 => (-1); case 1 => (-2); case w176 => 1 }))) })
  def f1(x: Int, y: Int): Int = (0 / { val v323: Int = 0; 7 })
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = ({ val v196: Int = (true match { case true => 7; case false => (-1) }); (-2) } match { case 0 => h2impl(f1((-2), 1), f1((-1), (-2))); case 1 => x; case w618 => (-1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => (-2); case Tuple1[w176] => 1 })]] }
  type F1[X <: Int, Y <: Int] = SafeDiv[0, (Tuple1[0] match { case Tuple1[v323] => ((v323 == v323) match { case true => 7 }) })]
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => 7; case false => (-1) })] match { case Tuple1[v196] => (-2) })] match { case Tuple1[0] => H2[F1[(-2), 1], F1[(-1), (-2)]]; case Tuple1[1] => X; case Tuple1[w618] => (-1) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
