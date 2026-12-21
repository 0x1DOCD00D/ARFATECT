package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2233:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(7) - (1 - 2))) })
  def f1(x: Int, y: Int): Int = f0(((3 * (-2)) + f0((-2), 7)), (-2))
  def f2(x: Int, y: Int): Int = ((!(0 < 3)) match { case true => (-2); case false => (((-2) + 1) % (-2)) })
  def f3(x: Int, y: Int): Int = { val v624: Int = f1((7 - 3), 1); 7 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[7] - (1 - 2))] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, ((3 * (-2)) + F0[H1, (-2), 7]), (-2)]
  type F2[X <: Int, Y <: Int] <: Int = ![(0 < 3)] match { case true => (-2); case false => SafeMod[((-2) + 1), (-2)] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[H1, (7 - 3), 1]] match { case Tuple1[v624] => ((v624 == v624) match { case true => 7 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(H1[7] - (-1))] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => a_1 }) })] match { case Tuple1[v624_2] => 7 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
