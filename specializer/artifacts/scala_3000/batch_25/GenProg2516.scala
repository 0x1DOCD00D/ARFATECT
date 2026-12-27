package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2516:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v100: Int = a; h1model(3) }) })
  def f1(x: Int, y: Int): Int = (((true || false) && (3 != (-1))) match { case true => (h2impl((-2), 7) / (true match { case true => 1; case false => (-1) })); case false => (-1) })
  def f2(x: Int, y: Int): Int = (h1model(x) match { case 0 => (0 + 3); case 1 => ((3 + 3) match { case 0 => x; case 1 => (0 * (-1)) }); case w821 => ((true || false) match { case true => (0 % (-1)); case false => (1 - (-1)) }) })
  def f3(x: Int, y: Int): Int = (x / f2(((-2) match { case 0 => 2; case 1 => 0 }), (false match { case true => 7; case false => 7 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[A] match { case Tuple1[v100] => H1[3] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true || false) && (3 != (-1))) match { case true => SafeDiv[H2[(-2), 7], (true match { case true => 1; case false => (-1) })]; case false => (-1) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[X]] match { case Tuple1[0] => (0 + 3); case Tuple1[1] => ((3 + 3) match { case 0 => X; case 1 => (0 * (-1)) }); case Tuple1[w821] => ((true || false) match { case true => SafeMod[0, (-1)]; case false => (1 - (-1)) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[X, F2[H1, ((-2) match { case 0 => 2; case 1 => 0 }), (false match { case true => 7; case false => 7 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[2, (Tuple1[Stuck[(-2)]] match { case Tuple1[x_1] => (Tuple1[H1[x_1]] match { case Tuple1[0] => 3; case Tuple1[1] => Stuck[6]; case Tuple1[w821_2] => 0 }) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
