package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2459:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v787: Int = 0; h1model(1) }) })
  def f1(x: Int, y: Int): Int = f0(((7 < 2) match { case true => x; case false => x }), y)
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = { val v678: Int = ((true match { case true => (-2); case false => 0 }) + ((-2) match { case 0 => (-1); case 1 => (-2) })); h1model((7 / 2)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[0] match { case Tuple1[v787] => ((v787 == v787) match { case true => H1[1] }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, ((7 < 2) match { case true => X; case false => X }), Y]
  type F2[X <: Int, Y <: Int] = 0
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((true match { case true => (-2); case false => 0 }) + ((-2) match { case 0 => (-1); case 1 => (-2) }))] match { case Tuple1[v678] => ((v678 == v678) match { case true => H1[SafeDiv[7, 2]] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[((-2) + Stuck[(-2)])] match { case Tuple1[v678_1] => ((v678_1 == v678_1) match { case true => H1[3] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
