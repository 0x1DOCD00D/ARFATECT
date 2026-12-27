package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2496:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((true match { case true => 3; case false => 1 }), h2impl((-2), 0))) })
  def f1(x: Int, y: Int): Int = (((2 + 7) + (2 - (-2))) match { case 0 => x; case 1 => 3 })
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = ((-1) / { val v23: Int = 7; f1(0, 0) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(true match { case true => 3; case false => 1 }), H2[(-2), 0]]] }
  type F1[X <: Int, Y <: Int] <: Int = ((2 + 7) + (2 - (-2))) match { case 0 => X; case 1 => 3 }
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] = SafeDiv[(-1), (Tuple1[7] match { case Tuple1[v23] => ((v23 == v23) match { case true => F1[0, 0] }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[(-1), Stuck[13]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
