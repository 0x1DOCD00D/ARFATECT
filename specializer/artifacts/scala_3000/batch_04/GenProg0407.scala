package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0407:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model(0))) })
  def f1(x: Int, y: Int): Int = 1
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = { val v795: Int = f0((7 match { case 0 => 3; case 1 => 2 }), (-1)); ((1 match { case 0 => 1; case 1 => 1; case w924 => (-2) }) * v795) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[0]]] }
  type F1[X <: Int, Y <: Int] = 1
  type F2[X <: Int, Y <: Int] = 7
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1, (7 match { case 0 => 3; case 1 => 2 }), (-1)]] match { case Tuple1[v795] => ((v795 == v795) match { case true => ((Tuple1[1] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w924] => (-2) }) * v795) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Stuck[7]] match { case Tuple1[n_1] => ((n_1 <= 0) match { case true => (-1); case false => Resf0_0[H1, (n_1 - 1), H1[H1[0]]] }) })] match { case Tuple1[v795_2] => (1 * v795_2) }
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), H1[H1[0]]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
