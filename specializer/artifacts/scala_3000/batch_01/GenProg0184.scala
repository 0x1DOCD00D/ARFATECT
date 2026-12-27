package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0184:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = { val v355: Int = { val v296: Int = y; x }; x }
  def f2(x: Int, y: Int): Int = ((h2impl((-1), 2) <= y) match { case true => x; case false => (x % (0 / (-2))) })
  def f3(x: Int, y: Int): Int = h1model(y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[v296] => X })] match { case Tuple1[v355] => X }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H2[(-1), 2] <= Y) match { case true => X; case false => SafeMod[X, SafeDiv[0, (-2)]] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
