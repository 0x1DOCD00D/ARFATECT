package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1073:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 * (-1)) / h1model(0))) })
  def f1(x: Int, y: Int): Int = { val v76: Int = x; ((false match { case true => (-2); case false => (-2) }) * { val v364: Int = 2; 7 }) }
  def f2(x: Int, y: Int): Int = 3
  def f3(x: Int, y: Int): Int = h1model(f0(x, (7 / 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeDiv[(3 * (-1)), H1[0]]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v76] => ((false match { case true => (-2); case false => (-2) }) * (Tuple1[2] match { case Tuple1[v364] => ((v364 == v364) match { case true => 7 }) })) }
  type F2[X <: Int, Y <: Int] = 3
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[F0[H1, X, SafeDiv[7, 0]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(Tuple1[SafeDiv[7, 0]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[SafeDiv[(-3), H1[0]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[SafeDiv[(-3), H1[0]]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => a_3 }) }) }) }) }) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
