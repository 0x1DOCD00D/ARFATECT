package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1086:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(1) % n)) })
  def f1(x: Int, y: Int): Int = { val v284: Int = 7; 2 }
  def f2(x: Int, y: Int): Int = ((2 * h1model((-1))) % ((true match { case true => 1; case false => (-2) }) * 3))
  def f3(x: Int, y: Int): Int = (true match { case true => ((2 match { case 0 => 3; case 1 => 1 }) - 3); case false => (y - ((-1) match { case 0 => 0; case 1 => (-2) })) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[H1[1], N]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[v284] => ((v284 == v284) match { case true => 2 }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(2 * H1[(-1)]), ((true match { case true => 1; case false => (-2) }) * 3)]
  type F3[X <: Int, Y <: Int] <: Int = true match { case true => ((2 match { case 0 => 3; case 1 => 1 }) - 3); case false => (Y - ((-1) match { case 0 => 0; case 1 => (-2) })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Stuck[2] - 3)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
