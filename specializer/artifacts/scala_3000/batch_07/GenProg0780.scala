package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0780:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = ((f0((-1), (-2)) / f0(7, 7)) match { case 0 => (((-2) != 0) match { case true => (2 + 7); case false => (2 match { case 0 => 0; case 1 => 3; case w635 => (-1) }) }); case 1 => x; case w762 => { val v270: Int = 1; (1 % (-1)) } })
  def f3(x: Int, y: Int): Int = (((3 < 0) || (3 != 0)) match { case true => h1model(((-2) match { case 0 => 7; case 1 => 2 })); case false => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[F0[(-1), (-2)], F0[7, 7]]] match { case Tuple1[0] => (((-2) != 0) match { case true => (2 + 7); case false => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w635] => (-1) }) }); case Tuple1[1] => X; case Tuple1[w762] => (Tuple1[1] match { case Tuple1[v270] => ((v270 == v270) match { case true => SafeMod[1, (-1)] }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((3 < 0) || (3 != 0)) match { case true => H1[((-2) match { case 0 => 7; case 1 => 2 })]; case false => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[Stuck[(-2)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
