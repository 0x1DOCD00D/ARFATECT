package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1562:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = { val v396: Int = f1(y, f0(0, 3)); (v396 - x) }
  def f3(x: Int, y: Int): Int = ((x / { val v999: Int = 2; (-2) }) match { case 0 => (h1model((-2)) / y); case 1 => f1((false match { case true => (-2); case false => (-2) }), f2((-2), 7)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[F1[Y, F0[0, 3]]] match { case Tuple1[v396] => ((v396 == v396) match { case true => (v396 - X) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeDiv[X, (Tuple1[2] match { case Tuple1[v999] => ((v999 == v999) match { case true => (-2) }) })] match { case 0 => SafeDiv[H1[(-2)], Y]; case 1 => F1[(false match { case true => (-2); case false => (-2) }), F2[(-2), 7]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[(-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
