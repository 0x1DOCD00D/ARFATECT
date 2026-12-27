package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0177:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = (((true && false) || (3 <= (-1))) match { case true => f0(((-2) - 0), (0 match { case 0 => 3; case 1 => (-1); case w521 => 7 })); case false => x })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (f1(h1model(3), (true match { case true => 7; case false => 2 })) match { case 0 => ({ val v218: Int = 3; 1 } * f2(3, (-1))); case 1 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true && false) || (3 <= (-1))) match { case true => F0[H1, ((-2) - 0), (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => (-1); case Tuple1[w521] => 7 })]; case false => X }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = F1[H1, H1[3], (true match { case true => 7; case false => 2 })] match { case 0 => ((Tuple1[3] match { case Tuple1[v218] => ((v218 == v218) match { case true => 1 }) }) * F2[3, (-1)]); case 1 => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (Tuple1[H1[3]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => x_1 }) }) match { case 0 => (1 * 3); case 1 => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
