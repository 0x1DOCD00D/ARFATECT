package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1080:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v24: Int = (true match { case true => 0; case false => 0 }); h1model(3) }) })
  def f1(x: Int, y: Int): Int = ((x - y) match { case 0 => 3; case 1 => ((-1) / x); case w678 => f0((-2), f0(1, 3)) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ((!(3 != 0)) match { case true => ((true || true) match { case true => y; case false => y }); case false => (h1model(0) match { case 0 => x; case 1 => y }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(true match { case true => 0; case false => 0 })] match { case Tuple1[v24] => H1[3] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(X - Y)] match { case Tuple1[0] => 3; case Tuple1[1] => SafeDiv[(-1), X]; case Tuple1[w678] => F0[H1, (-2), F0[H1, 1, 3]] }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(3 != 0)] match { case true => ((true || true) match { case true => Y; case false => Y }); case false => (H1[0] match { case 0 => X; case 1 => Y }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = H1[0] match { case 0 => 2; case 1 => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
