package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2264:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(7)) })
  def f1(x: Int, y: Int): Int = f0(h1model(f0((-1), 3)), 1)
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = f1(h1model(y), { val v529: Int = { val v869: Int = (-2); 2 }; y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[7]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H1[F0[H1, (-1), 3]], 1]
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, H1[Y], (Tuple1[(Tuple1[(-2)] match { case Tuple1[v869] => ((v869 == v869) match { case true => 2 }) })] match { case Tuple1[v529] => Y })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[Y]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[H1[3]] match { case Tuple1[n_2] => ((n_2 == n_2) match { case true => ((n_2 <= 0) match { case true => 1; case false => Resf0_0[H1, (n_2 - 1), H1[7]] }) }) }) }) }
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), H1[7]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
