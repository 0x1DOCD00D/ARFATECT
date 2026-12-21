package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0991:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = ((-1) match { case 0 => (((-1) + 2) % f1(2, 1)); case 1 => (x match { case 0 => (false match { case true => (-2); case false => 1 }); case 1 => (0 match { case 0 => 3; case 1 => 0 }); case w43 => 3 }); case w625 => ((3 / 1) match { case 0 => ((-2) * (-2)); case 1 => (true match { case true => (-1); case false => 3 }); case w456 => (false match { case true => 1; case false => 0 }) }) })
  def f3(x: Int, y: Int): Int = { val v635: Int = ((0 + 7) / (0 + 0)); (0 / ((-1) - 0)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(-1)] match { case Tuple1[0] => SafeMod[((-1) + 2), F1[2, 1]]; case Tuple1[1] => (Tuple1[X] match { case Tuple1[0] => (false match { case true => (-2); case false => 1 }); case Tuple1[1] => (0 match { case 0 => 3; case 1 => 0 }); case Tuple1[w43] => 3 }); case Tuple1[w625] => (Tuple1[SafeDiv[3, 1]] match { case Tuple1[0] => ((-2) * (-2)); case Tuple1[1] => (true match { case true => (-1); case false => 3 }); case Tuple1[w456] => (false match { case true => 1; case false => 0 }) }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(0 + 7), (0 + 0)]] match { case Tuple1[v635] => ((v635 == v635) match { case true => SafeDiv[0, ((-1) - 0)] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeDiv[7, 0]] match { case Tuple1[v635_1] => ((v635_1 == v635_1) match { case true => 0 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
