package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2836:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = ((f0(3, (-1)) match { case 0 => 7; case 1 => 0; case w994 => (0 - (-1)) }) % x)
  def f2(x: Int, y: Int): Int = f0(2, f1((0 * 2), (3 - 3)))
  def f3(x: Int, y: Int): Int = { val v753: Int = { val v778: Int = (0 match { case 0 => 0; case 1 => 0; case w81 => 0 }); (2 / 0) }; 7 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[X <: Int, Y <: Int] = SafeMod[(Tuple1[F0[3, (-1)]] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w994] => (0 - (-1)) }), X]
  type F2[X <: Int, Y <: Int] = F0[2, F1[(0 * 2), (3 - 3)]]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w81] => 0 })] match { case Tuple1[v778] => SafeDiv[2, 0] })] match { case Tuple1[v753] => 7 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeDiv[2, 0]] match { case Tuple1[v753_1] => ((v753_1 == v753_1) match { case true => 7 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
