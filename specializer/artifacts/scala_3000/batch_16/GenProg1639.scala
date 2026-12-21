package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1639:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => 7; case false => 0 }) * (0 / 1))) })
  def f1(x: Int, y: Int): Int = (true match { case true => 7; case false => 7 })
  def f2(x: Int, y: Int): Int = (((1 % 0) == x) match { case true => x; case false => { val v455: Int = (0 * 0); 0 } })
  def f3(x: Int, y: Int): Int = (x match { case 0 => (f2(1, (-1)) / (true match { case true => 0; case false => 1 })); case 1 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((false match { case true => 7; case false => 0 }) * SafeDiv[0, 1])] }
  type F1[X <: Int, Y <: Int] <: Int = true match { case true => 7; case false => 7 }
  type F2[X <: Int, Y <: Int] <: Int = (SafeMod[1, 0] == X) match { case true => X; case false => (Tuple1[(0 * 0)] match { case Tuple1[v455] => ((v455 == v455) match { case true => 0 }) }) }
  type F3[X <: Int, Y <: Int] <: Int = X match { case 0 => SafeDiv[F2[1, (-1)], (true match { case true => 0; case false => 1 })]; case 1 => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
