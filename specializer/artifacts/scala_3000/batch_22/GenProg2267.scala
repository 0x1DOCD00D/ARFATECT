package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2267:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v170: Int = 7; v170 }) })
  def f1(x: Int, y: Int): Int = h1model(h1model(x))
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (((false || true) && true) match { case true => x; case false => ((0 match { case 0 => 1; case 1 => 1; case w784 => (-1) }) match { case 0 => 7; case 1 => y; case w774 => 0 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[7] match { case Tuple1[v170] => ((v170 == v170) match { case true => v170 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[H1[X]]
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] <: Int = ((false || true) && true) match { case true => X; case false => (Tuple1[(Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w784] => (-1) })] match { case Tuple1[0] => 7; case Tuple1[1] => Y; case Tuple1[w774] => 0 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
