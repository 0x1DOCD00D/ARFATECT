package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2543:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = (((2 match { case 0 => (-1); case 1 => 0; case w399 => 2 }) <= (true match { case true => 0; case false => 2 })) match { case true => f0(((-1) % 3), (2 / 1)); case false => y })
  def f3(x: Int, y: Int): Int = f0(h2impl((2 + 0), y), f1(y, (true match { case true => 0; case false => 0 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] <: Int = ((Tuple1[2] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w399] => 2 }) <= (true match { case true => 0; case false => 2 })) match { case true => F0[SafeMod[(-1), 3], SafeDiv[2, 1]]; case false => Y }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2[(2 + 0), Y], F1[Y, (true match { case true => 0; case false => 0 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[2, Y]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => 0; case false => Resf0_0[(n_1 - 1)] }) }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 0; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
