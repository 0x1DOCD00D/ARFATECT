package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2471:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v732: Int = h2impl(7, 2); ((-2) + 1) }) })
  def f1(x: Int, y: Int): Int = h1model(x)
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (((true match { case true => (-2); case false => 0 }) * (0 match { case 0 => (-2); case 1 => 2 })) * x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[H2[7, 2]] match { case Tuple1[v732] => ((v732 == v732) match { case true => ((-2) + 1) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] = (((true match { case true => (-2); case false => 0 }) * (0 match { case 0 => (-2); case 1 => 2 })) * X)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 8
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 8]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 8]
  val rtloCheck1 = summon[Resf3_0[0] =:= 8]
  val rtloCheck2 = summon[Resf3_0[1] =:= 8]
  val rtloCheck3 = summon[Resf3_0[4] =:= 8]
