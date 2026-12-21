package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1418:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((false match { case true => 0; case false => 1 }))) })
  def f1(x: Int, y: Int): Int = ({ val v980: Int = (true match { case true => 7; case false => 3 }); h1model(3) } - 1)
  def f2(x: Int, y: Int): Int = (((0 / (-1)) < 2) match { case true => 3; case false => h2impl(h1model((-1)), x) })
  def f3(x: Int, y: Int): Int = { val v953: Int = f1(h2impl(0, (-1)), ((-1) match { case 0 => 0; case 1 => (-1) })); y }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(false match { case true => 0; case false => 1 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(true match { case true => 7; case false => 3 })] match { case Tuple1[v980] => H1[3] }) - 1)
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (SafeDiv[0, (-1)] < 2) match { case true => 3; case false => H2[H1[(-1)], X] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[H1, H2[0, (-1)], ((-1) match { case 0 => 0; case 1 => (-1) })]] match { case Tuple1[v953] => ((v953 == v953) match { case true => Y }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[0, (-1)]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[Stuck[(-1)]] match { case Tuple1[y_2] => (H1[3] - 1) }) }) })] match { case Tuple1[v953_3] => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
