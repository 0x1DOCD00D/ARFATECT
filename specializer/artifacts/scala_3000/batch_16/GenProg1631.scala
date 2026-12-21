package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1631:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0(y, f0(y, (true match { case true => 1; case false => (-1) })))
  def f2(x: Int, y: Int): Int = ({ val v333: Int = ((-2) * (-2)); (1 * 7) } / (h1model(0) match { case 0 => ((-1) - 3); case 1 => (false match { case true => 3; case false => 2 }) }))
  def f3(x: Int, y: Int): Int = { val v542: Int = f2((true match { case true => (-2); case false => 7 }), h2impl((-1), (-1))); (-2) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = F0[Y, F0[Y, (true match { case true => 1; case false => (-1) })]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[((-2) * (-2))] match { case Tuple1[v333] => ((v333 == v333) match { case true => (1 * 7) }) }), (H1[0] match { case 0 => ((-1) - 3); case 1 => (false match { case true => 3; case false => 2 }) })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F2[H1, (true match { case true => (-2); case false => 7 }), H2[(-1), (-1)]]] match { case Tuple1[v542] => ((v542 == v542) match { case true => (-2) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[(-1), (-1)]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => SafeDiv[7, (H1[0] match { case 0 => (-4); case 1 => 2 })] }) })] match { case Tuple1[v542_2] => (-2) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
