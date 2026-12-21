package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0628:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 7) })
  def f1(x: Int, y: Int): Int = (((2 match { case 0 => (-2); case 1 => 7; case w374 => 2 }) match { case 0 => (3 % (-1)); case 1 => (0 - 1); case w725 => 1 }) match { case 0 => ((0 % (-2)) - 3); case 1 => h1model(x); case w822 => h1model(y) })
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = { val v774: Int = f0((1 + (-1)), y); ((0 match { case 0 => 7; case 1 => (-2); case w970 => 0 }) / (2 match { case 0 => (-2); case 1 => 0; case w878 => 0 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 7] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[2] match { case Tuple1[0] => (-2); case Tuple1[1] => 7; case Tuple1[w374] => 2 })] match { case Tuple1[0] => SafeMod[3, (-1)]; case Tuple1[1] => (0 - 1); case Tuple1[w725] => 1 })] match { case Tuple1[0] => (SafeMod[0, (-2)] - 3); case Tuple1[1] => H1[X]; case Tuple1[w822] => H1[Y] }
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[F0[(1 + (-1)), Y]] match { case Tuple1[v774] => ((v774 == v774) match { case true => SafeDiv[(Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => (-2); case Tuple1[w970] => 0 }), (Tuple1[2] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w878] => 0 })] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[7, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
