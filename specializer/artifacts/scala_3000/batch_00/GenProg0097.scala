package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0097:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (1 + (2 match { case 0 => ((-1) % (-1)); case 1 => ((-2) + (-2)) }))
  def f3(x: Int, y: Int): Int = (((-2) != f2(2, 1)) match { case true => ((3 / 0) match { case 0 => 0; case 1 => h2impl((-2), 3); case w983 => (2 * 7) }); case false => (0 match { case 0 => (1 + (-2)); case 1 => ((-2) / 7); case w897 => { val v468: Int = 2; 7 } }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = (1 + (2 match { case 0 => SafeMod[(-1), (-1)]; case 1 => ((-2) + (-2)) }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((-2) != F2[2, 1]) match { case true => (Tuple1[SafeDiv[3, 0]] match { case Tuple1[0] => 0; case Tuple1[1] => H2[(-2), 3]; case Tuple1[w983] => (2 * 7) }); case false => (Tuple1[0] match { case Tuple1[0] => (1 + (-2)); case Tuple1[1] => SafeDiv[(-2), 7]; case Tuple1[w897] => (Tuple1[2] match { case Tuple1[v468] => ((v468 == v468) match { case true => 7 }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = ((-2) != (1 + Stuck[2])) match { case true => (Tuple1[SafeDiv[3, 0]] match { case Tuple1[0] => 0; case Tuple1[1] => H2[(-2), 3]; case Tuple1[w983_1] => 14 }); case false => (-1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
