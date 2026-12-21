package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2197:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((2 * (-1)))) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = (f2((7 match { case 0 => 0; case 1 => (-1) }), { val v276: Int = (-2); (-2) }) match { case 0 => (y - ((-1) % 3)); case 1 => ((1 != 2) match { case true => x; case false => 0 }); case w632 => ({ val v760: Int = 2; 2 } % 3) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(2 * (-1))]] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[F2[(7 match { case 0 => 0; case 1 => (-1) }), (Tuple1[(-2)] match { case Tuple1[v276] => ((v276 == v276) match { case true => (-2) }) })]] match { case Tuple1[0] => (Y - SafeMod[(-1), 3]); case Tuple1[1] => ((1 != 2) match { case true => X; case false => 0 }); case Tuple1[w632] => SafeMod[(Tuple1[2] match { case Tuple1[v760] => ((v760 == v760) match { case true => 2 }) }), 3] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Tuple1[Stuck[7]] match { case Tuple1[x_1] => 0 })] match { case Tuple1[0] => (Y - (-1)); case Tuple1[1] => 2; case Tuple1[w632_2] => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
