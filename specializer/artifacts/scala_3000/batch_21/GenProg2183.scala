package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2183:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 * (-1)) match { case 0 => a; case 1 => h1model((-1)); case w503 => n })) })
  def f1(x: Int, y: Int): Int = ((f0(3, 3) - (-2)) match { case 0 => (false match { case true => (3 match { case 0 => 0; case 1 => 3 }); case false => x }); case 1 => x })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ((f0(3, 0) % 0) / ((3 < 0) match { case true => (true match { case true => 0; case false => (-1) }); case false => (0 - 1) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(2 * (-1))] match { case Tuple1[0] => A; case Tuple1[1] => H1[(-1)]; case Tuple1[w503] => N })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[H1, 3, 3] - (-2)) match { case 0 => (false match { case true => (3 match { case 0 => 0; case 1 => 3 }); case false => X }); case 1 => X }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[SafeMod[F0[H1, 3, 0], 0], ((3 < 0) match { case true => (true match { case true => 0; case false => (-1) }); case false => (0 - 1) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[SafeMod[1, 0], (-1)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
