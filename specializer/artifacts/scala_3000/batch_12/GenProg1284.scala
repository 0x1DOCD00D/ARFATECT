package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1284:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = { val v533: Int = y; 1 }
  def f3(x: Int, y: Int): Int = (({ val v65: Int = 0; 2 } / f0((-2), (-1))) match { case 0 => ((3 * 1) * 3); case 1 => { val v43: Int = (2 * (-1)); h2impl(0, 7) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v533] => 1 }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeDiv[(Tuple1[0] match { case Tuple1[v65] => ((v65 == v65) match { case true => 2 }) }), F0[(-2), (-1)]] match { case 0 => ((3 * 1) * 3); case 1 => (Tuple1[(2 * (-1))] match { case Tuple1[v43] => ((v43 == v43) match { case true => H2[0, 7] }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[(-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
