package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1351:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v280: Int = n; ((-1) * 0) }) })
  def f1(x: Int, y: Int): Int = (y + 3)
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (f1(f2(0, 0), f0(0, 1)) match { case 0 => (((-2) == 3) match { case true => y; case false => (0 % 2) }); case 1 => h1model((3 match { case 0 => 2; case 1 => 1; case w37 => 1 })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v280] => ((-1) * 0) })] }
  type F1[X <: Int, Y <: Int] = (Y + 3)
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = F1[F2[0, 0], F0[0, 1]] match { case 0 => (((-2) == 3) match { case true => Y; case false => SafeMod[0, 2] }); case 1 => H1[(Tuple1[3] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w37] => 1 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[4]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
