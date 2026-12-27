package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2828:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true match { case true => 7; case false => (-2) }) - 1)) })
  def f1(x: Int, y: Int): Int = (h2impl(1, (7 match { case 0 => 3; case 1 => 0 })) match { case 0 => 1; case 1 => x; case w35 => { val v90: Int = y; (2 / 0) } })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = f1(f2(h1model(2), { val v262: Int = (-1); 1 }), (h2impl(1, 3) + (false match { case true => (-1); case false => (-1) })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((true match { case true => 7; case false => (-2) }) - 1)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[1, (7 match { case 0 => 3; case 1 => 0 })]] match { case Tuple1[0] => 1; case Tuple1[1] => X; case Tuple1[w35] => (Tuple1[Y] match { case Tuple1[v90] => SafeDiv[2, 0] }) }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, F2[H1[2], (Tuple1[(-1)] match { case Tuple1[v262] => ((v262 == v262) match { case true => 1 }) })], (H2[1, 3] + (false match { case true => (-1); case false => (-1) }))]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[2]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => x_1 }) })] match { case Tuple1[x_2] => (Tuple1[(H2[1, 3] + (-1))] match { case Tuple1[y_3] => ((y_3 == y_3) match { case true => (Tuple1[H2[1, Stuck[7]]] match { case Tuple1[0] => 1; case Tuple1[1] => x_2; case Tuple1[w35_4] => SafeDiv[2, 0] }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
