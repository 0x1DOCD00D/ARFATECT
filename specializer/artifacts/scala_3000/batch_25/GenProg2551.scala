package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2551:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 7) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => (0 / f0(0, (-2))); case 1 => h2impl(y, (-1)); case w972 => h1model({ val v778: Int = (-1); 3 }) })
  def f2(x: Int, y: Int): Int = f0(y, 7)
  def f3(x: Int, y: Int): Int = (((true && false) match { case true => f2((-2), 2); case false => (7 match { case 0 => 0; case 1 => 3 }) }) match { case 0 => (-2); case 1 => 0; case w591 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 7] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => SafeDiv[0, F0[0, (-2)]]; case Tuple1[1] => H2[Y, (-1)]; case Tuple1[w972] => H1[(Tuple1[(-1)] match { case Tuple1[v778] => ((v778 == v778) match { case true => 3 }) })] }
  type F2[X <: Int, Y <: Int] = F0[Y, 7]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((true && false) match { case true => F2[(-2), 2]; case false => (7 match { case 0 => 0; case 1 => 3 }) })] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w591] => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Stuck[7]] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w591_1] => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
