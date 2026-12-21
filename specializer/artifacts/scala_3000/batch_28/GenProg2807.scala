package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2807:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((1 + (3 - 0)) / ((true match { case true => 0; case false => 0 }) % h1model((-2))))
  def f2(x: Int, y: Int): Int = ((!(1 < 3)) match { case true => (7 % h2impl(3, 7)); case false => h1model(x) })
  def f3(x: Int, y: Int): Int = h2impl(f2(f1(0, (-1)), 2), x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(1 + (3 - 0)), SafeMod[(true match { case true => 0; case false => 0 }), H1[(-2)]]]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(1 < 3)] match { case true => SafeMod[7, H2[3, 7]]; case false => H1[X] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F2[H1, H2, F1[H1, 0, (-1)], 2], X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(Tuple1[SafeDiv[4, SafeMod[0, H1[(-2)]]]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => H1[x_1] }) }), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
