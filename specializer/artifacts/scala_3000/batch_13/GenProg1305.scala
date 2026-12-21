package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1305:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n match { case 0 => h1model(1); case 1 => n; case w179 => 0 })) })
  def f1(x: Int, y: Int): Int = f0((y match { case 0 => ((-2) match { case 0 => 0; case 1 => 2 }); case 1 => 2 }), { val v118: Int = (-1); { val v344: Int = 7; (-2) } })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (((3 / 0) == (true match { case true => 1; case false => 1 })) match { case true => ((true match { case true => 2; case false => (-2) }) / (true match { case true => 2; case false => 7 })); case false => f0(h2impl(7, 1), (-1)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[N] match { case Tuple1[0] => H1[1]; case Tuple1[1] => N; case Tuple1[w179] => 0 })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (Y match { case 0 => ((-2) match { case 0 => 0; case 1 => 2 }); case 1 => 2 }), (Tuple1[(-1)] match { case Tuple1[v118] => ((v118 == v118) match { case true => (Tuple1[7] match { case Tuple1[v344] => ((v344 == v344) match { case true => (-2) }) }) }) })]
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (SafeDiv[3, 0] == (true match { case true => 1; case false => 1 })) match { case true => SafeDiv[(true match { case true => 2; case false => (-2) }), (true match { case true => 2; case false => 7 })]; case false => F0[H1, H2[7, 1], (-1)] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (SafeDiv[3, 0] == 1) match { case true => 1; case false => (Tuple1[H2[7, 1]] match { case Tuple1[n_c3] => ((n_c3 == n_c3) match { case true => ((n_c3 <= 0) match { case true => (-1); case false => Resf0_1[H1, (n_c3 - 1), (Tuple1[n_c3] match { case Tuple1[0] => H1[1]; case Tuple1[1] => n_c3; case Tuple1[w179_c2] => 0 })] }) }) }) }
  type Resf0_1[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_1[H1, (N - 1), (Tuple1[N] match { case Tuple1[0] => H1[1]; case Tuple1[1] => N; case Tuple1[w179_2] => 0 })] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
