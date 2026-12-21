package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2265:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ((0 match { case 0 => (7 + 1); case 1 => 3; case w819 => (-1) }) match { case 0 => (((-2) < 2) match { case true => 0; case false => 3 }); case 1 => ((7 match { case 0 => 1; case 1 => 1; case w703 => 0 }) + x) })
  def f2(x: Int, y: Int): Int = 2
  def f3(x: Int, y: Int): Int = f2(((2 % (-2)) match { case 0 => (1 - 2); case 1 => h2impl(2, (-1)); case w769 => x }), h1model(f1((-2), 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = (Tuple1[0] match { case Tuple1[0] => (7 + 1); case Tuple1[1] => 3; case Tuple1[w819] => (-1) }) match { case 0 => (((-2) < 2) match { case true => 0; case false => 3 }); case 1 => ((Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w703] => 0 }) + X) }
  type F2[X <: Int, Y <: Int] = 2
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[(Tuple1[SafeMod[2, (-2)]] match { case Tuple1[0] => (1 - 2); case Tuple1[1] => H2[2, (-1)]; case Tuple1[w769] => X }), H1[F1[(-2), 0]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[Stuck[8]]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => 2 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
