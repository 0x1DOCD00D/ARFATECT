package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0856:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = ((f0(0, 0) - (3 - 2)) match { case 0 => ((0 - 0) % (true match { case true => 0; case false => 2 })); case 1 => ((2 / 0) + f0((-2), 2)); case w84 => (f0((-1), (-1)) match { case 0 => y; case 1 => x; case w766 => { val v213: Int = 7; 0 } }) })
  def f2(x: Int, y: Int): Int = (f0(3, { val v735: Int = (-1); 2 }) - 0)
  def f3(x: Int, y: Int): Int = f0(7, 0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(F0[H1, 0, 0] - (3 - 2))] match { case Tuple1[0] => SafeMod[(0 - 0), (true match { case true => 0; case false => 2 })]; case Tuple1[1] => (SafeDiv[2, 0] + F0[H1, (-2), 2]); case Tuple1[w84] => (Tuple1[F0[H1, (-1), (-1)]] match { case Tuple1[0] => Y; case Tuple1[1] => X; case Tuple1[w766] => (Tuple1[7] match { case Tuple1[v213] => ((v213 == v213) match { case true => 0 }) }) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F0[H1, 3, (Tuple1[(-1)] match { case Tuple1[v735] => ((v735 == v735) match { case true => 2 }) })] - 0)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, 7, 0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[0]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[a_1]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[a_2]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[a_3]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => (Tuple1[H1[a_4]] match { case Tuple1[a_5] => ((a_5 == a_5) match { case true => (Tuple1[H1[a_5]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H1[a_6]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => a_7 }) }) }) }) }) }) }) }) }) }) }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
