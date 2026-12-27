package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2860:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h2impl((-2), 1))) })
  def f1(x: Int, y: Int): Int = ((x / f0(0, 3)) match { case 0 => 3; case 1 => ((!false) match { case true => (7 * 0); case false => (3 - 1) }); case w789 => { val v689: Int = y; (true match { case true => (-2); case false => (-2) }) } })
  def f2(x: Int, y: Int): Int = f0(x, ((false match { case true => 0; case false => 0 }) % (7 + (-1))))
  def f3(x: Int, y: Int): Int = ((-2) match { case 0 => x; case 1 => (-1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H1[H2[(-2), 1]]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[X, F0[H1, H2, 0, 3]]] match { case Tuple1[0] => 3; case Tuple1[1] => (![false] match { case true => (7 * 0); case false => (3 - 1) }); case Tuple1[w789] => (Tuple1[Y] match { case Tuple1[v689] => (true match { case true => (-2); case false => (-2) }) }) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H2, X, SafeMod[(false match { case true => 0; case false => 0 }), (7 + (-1))]]
  type F3[X <: Int, Y <: Int] <: Int = (-2) match { case 0 => X; case 1 => (-1) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[(-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
