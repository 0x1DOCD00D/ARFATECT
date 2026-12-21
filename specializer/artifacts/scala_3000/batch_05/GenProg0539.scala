package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0539:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(0) % a)) })
  def f1(x: Int, y: Int): Int = { val v528: Int = (f0(0, 1) * h1model(1)); ((true match { case true => (-1); case false => 3 }) match { case 0 => (false match { case true => 7; case false => 0 }); case 1 => f0(3, 7); case w342 => ((-1) match { case 0 => 7; case 1 => 2; case w169 => (-1) }) }) }
  def f2(x: Int, y: Int): Int = { val v534: Int = ((true match { case true => (-1); case false => 0 }) / f0(1, 0)); ((7 match { case 0 => 1; case 1 => 7 }) * f1((-2), 1)) }
  def f3(x: Int, y: Int): Int = { val v316: Int = y; (((-2) match { case 0 => 0; case 1 => (-2); case w846 => (-2) }) / 0) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[H1[0], A]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(F0[H1, 0, 1] * H1[1])] match { case Tuple1[v528] => ((v528 == v528) match { case true => (Tuple1[(true match { case true => (-1); case false => 3 })] match { case Tuple1[0] => (false match { case true => 7; case false => 0 }); case Tuple1[1] => F0[H1, 3, 7]; case Tuple1[w342] => (Tuple1[(-1)] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w169] => (-1) }) }) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(true match { case true => (-1); case false => 0 }), F0[H1, 1, 0]]] match { case Tuple1[v534] => ((v534 == v534) match { case true => ((7 match { case 0 => 1; case 1 => 7 }) * F1[H1, (-2), 1]) }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v316] => SafeDiv[(Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w846] => (-2) }), 0] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[(-2), 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
