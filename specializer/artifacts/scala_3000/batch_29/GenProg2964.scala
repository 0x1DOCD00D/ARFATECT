package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2964:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(0)) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = h1model((y * { val v48: Int = 1; 7 }))
  def f3(x: Int, y: Int): Int = { val v170: Int = f1(y, f2(1, (-2))); ((0 match { case 0 => (-2); case 1 => 7 }) % (2 / 1)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[0]] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Y * (Tuple1[1] match { case Tuple1[v48] => ((v48 == v48) match { case true => 7 }) }))]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[Y, F2[H1, 1, (-2)]]] match { case Tuple1[v170] => ((v170 == v170) match { case true => SafeMod[(0 match { case 0 => (-2); case 1 => 7 }), SafeDiv[2, 1]] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[(-14)]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => 0 }) })] match { case Tuple1[v170_2] => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
