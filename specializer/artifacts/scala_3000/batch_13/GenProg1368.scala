package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1368:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = h1model(y)
  def f3(x: Int, y: Int): Int = f0(f0((7 + 0), ((-1) - 0)), (h2impl(0, 7) / h1model((-1))))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[Y]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[F0[(7 + 0), ((-1) - 0)], SafeDiv[H2[0, 7], H1[(-1)]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[H2[0, 7], H1[(-1)]]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => a_1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 3]
