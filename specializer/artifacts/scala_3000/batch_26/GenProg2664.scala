package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2664:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v124: Int = 0; 3 } / (0 / 2))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = f1(((!false) match { case true => h1model((-2)); case false => 0 }), ((false match { case true => 1; case false => (-2) }) match { case 0 => f0(2, 7); case 1 => (3 % 7) }))
  def f3(x: Int, y: Int): Int = ((((-2) / 0) - (1 * 0)) / { val v21: Int = (0 / 1); f2(3, (-2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(Tuple1[0] match { case Tuple1[v124] => ((v124 == v124) match { case true => 3 }) }), SafeDiv[0, 2]]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[(![false] match { case true => H1[(-2)]; case false => 0 }), ((false match { case true => 1; case false => (-2) }) match { case 0 => F0[2, 7]; case 1 => SafeMod[3, 7] })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(SafeDiv[(-2), 0] - (1 * 0)), (Tuple1[SafeDiv[0, 1]] match { case Tuple1[v21] => ((v21 == v21) match { case true => F2[H1, 3, (-2)] }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[(SafeDiv[(-2), 0] - 0), (Tuple1[H1[(-2)]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[Stuck[(-2)]] match { case Tuple1[y_2] => y_2 }) }) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
