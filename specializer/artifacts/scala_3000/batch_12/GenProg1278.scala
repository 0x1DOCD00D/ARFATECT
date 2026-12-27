package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1278:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) match { case 0 => 1; case 1 => (-2); case w285 => (-1) }) match { case 0 => (2 * 0); case 1 => h2impl(1, 3) })) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = f1(x, x)
  def f3(x: Int, y: Int): Int = ((!(0 <= (-2))) match { case true => f1((-2), f0(2, (-1))); case false => (f0(3, 1) % h1model(1)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), ((Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w285] => (-1) }) match { case 0 => (2 * 0); case 1 => H2[1, 3] })] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[X <: Int, Y <: Int] = F1[X, X]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(0 <= (-2))] match { case true => F1[(-2), F0[H2, 2, (-1)]]; case false => SafeMod[F0[H2, 3, 1], H1[1]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Tuple1[Stuck[(-1)]] match { case Tuple1[a_1] => (Tuple1[Stuck[(-1)]] match { case Tuple1[a_2] => a_2 }) })] match { case Tuple1[y_3] => 7 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
