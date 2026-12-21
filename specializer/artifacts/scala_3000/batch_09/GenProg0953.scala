package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0953:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v835: Int = h1model(3); (0 / 7) }) })
  def f1(x: Int, y: Int): Int = ((f0(2, 7) match { case 0 => (0 % 7); case 1 => (3 - 3); case w559 => { val v478: Int = 0; 1 } }) * (0 match { case 0 => h1model(0); case 1 => (false match { case true => 7; case false => 0 }) }))
  def f2(x: Int, y: Int): Int = f1(7, x)
  def f3(x: Int, y: Int): Int = ((2 % f2(0, 2)) - ((true match { case true => (-2); case false => 3 }) - (0 / 3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[3]] match { case Tuple1[v835] => ((v835 == v835) match { case true => SafeDiv[0, 7] }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[F0[H1, 2, 7]] match { case Tuple1[0] => SafeMod[0, 7]; case Tuple1[1] => (3 - 3); case Tuple1[w559] => (Tuple1[0] match { case Tuple1[v478] => ((v478 == v478) match { case true => 1 }) }) }) * (0 match { case 0 => H1[0]; case 1 => (false match { case true => 7; case false => 0 }) }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, 7, X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (SafeMod[2, F2[H1, 0, 2]] - ((true match { case true => (-2); case false => 3 }) - SafeDiv[0, 3]))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (SafeMod[2, ((Tuple1[(Tuple1[(Tuple1[H1[3]] match { case Tuple1[v835_1] => ((v835_1 == v835_1) match { case true => 0 }) })] match { case Tuple1[a_2] => (Tuple1[(Tuple1[H1[3]] match { case Tuple1[v835_3] => ((v835_3 == v835_3) match { case true => 0 }) })] match { case Tuple1[a_4] => a_4 }) })] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w559_5] => 1 }) * H1[0])] - (-2))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
