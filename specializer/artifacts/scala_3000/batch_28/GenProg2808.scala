package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2808:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!false) match { case true => h1model(0); case false => (2 * (-1)) })) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = 2
  def f3(x: Int, y: Int): Int = (h2impl(((-1) match { case 0 => 0; case 1 => (-1) }), (2 / 7)) + { val v963: Int = ((-1) match { case 0 => (-1); case 1 => 0; case w729 => 2 }); 0 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (![false] match { case true => H1[0]; case false => (2 * (-1)) })] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[X <: Int, Y <: Int] = 2
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[((-1) match { case 0 => 0; case 1 => (-1) }), SafeDiv[2, 7]] + (Tuple1[(Tuple1[(-1)] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w729] => 2 })] match { case Tuple1[v963] => 0 }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H2[Stuck[(-1)], 0] + 0)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
