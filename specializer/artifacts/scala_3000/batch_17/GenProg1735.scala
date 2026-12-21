package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1735:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v472: Int = h2impl(0, 2); 7 }) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = f2(f0((2 match { case 0 => 3; case 1 => (-2) }), (3 / 0)), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[H2[0, 2]] match { case Tuple1[v472] => ((v472 == v472) match { case true => 7 }) })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] = X
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[F0[H2, (2 match { case 0 => 3; case 1 => (-2) }), SafeDiv[3, 0]], Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Stuck[2]] match { case Tuple1[n_1] => (Tuple1[SafeDiv[3, 0]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => ((n_1 <= 0) match { case true => a_2; case false => Resf0_0[H2, (n_1 - 1), (Tuple1[H2[0, 2]] match { case Tuple1[v472_3] => ((v472_3 == v472_3) match { case true => 7 }) })] }) }) }) })] match { case Tuple1[x_4] => x_4 }
  type Resf0_0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H2, (N - 1), (Tuple1[H2[0, 2]] match { case Tuple1[v472_5] => ((v472_5 == v472_5) match { case true => 7 }) })] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
