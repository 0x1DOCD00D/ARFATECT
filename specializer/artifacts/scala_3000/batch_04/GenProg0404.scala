package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0404:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((3 match { case 0 => (-2); case 1 => 0; case w63 => 7 }))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = f0(f0(7, (1 match { case 0 => 7; case 1 => (-2) })), (true match { case true => (1 * (-2)); case false => f1(0, (-1)) }))
  def f3(x: Int, y: Int): Int = ({ val v904: Int = { val v851: Int = 0; (-2) }; { val v512: Int = (-1); (-1) } } * ((0 <= 2) match { case true => f2(1, 0); case false => (true match { case true => (-2); case false => 2 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[3] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w63] => 7 })]] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, F0[H1, 7, (1 match { case 0 => 7; case 1 => (-2) })], (true match { case true => (1 * (-2)); case false => F1[0, (-1)] })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(Tuple1[0] match { case Tuple1[v851] => ((v851 == v851) match { case true => (-2) }) })] match { case Tuple1[v904] => (Tuple1[(-1)] match { case Tuple1[v512] => ((v512 == v512) match { case true => (-1) }) }) }) * ((0 <= 2) match { case true => F2[H1, 1, 0]; case false => (true match { case true => (-2); case false => 2 }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((-1) * (Tuple1[(Tuple1[H1[7]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[7]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[7]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[7]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => (Tuple1[H1[7]] match { case Tuple1[a_5] => ((a_5 == a_5) match { case true => (Tuple1[H1[7]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H1[7]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => a_7 }) }) }) }) }) }) }) }) }) }) }) }) }) })] match { case Tuple1[n_8] => ((n_8 <= 0) match { case true => (-2); case false => Resf0_0[H1, (n_8 - 1), H1[7]] }) }))
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), H1[7]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
