package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0387:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((0 % 0))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (y match { case 0 => (3 / x); case 1 => (false match { case true => x; case false => x }); case w587 => w587 })
  def f3(x: Int, y: Int): Int = ({ val v438: Int = 0; (1 % 3) } * ((0 % (-2)) % { val v342: Int = (-2); 0 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[SafeMod[0, 0]]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => SafeDiv[3, X]; case Tuple1[1] => (false match { case true => X; case false => X }); case Tuple1[w587] => w587 }
  type F3[X <: Int, Y <: Int] = ((Tuple1[0] match { case Tuple1[v438] => ((v438 == v438) match { case true => SafeMod[1, 3] }) }) * SafeMod[SafeMod[0, (-2)], (Tuple1[(-2)] match { case Tuple1[v342] => ((v342 == v342) match { case true => 0 }) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (1 * SafeMod[0, 0])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
