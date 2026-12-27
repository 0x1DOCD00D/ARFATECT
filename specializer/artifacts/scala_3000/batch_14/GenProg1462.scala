package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1462:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v708: Int = (-1); (-1) } match { case 0 => (true match { case true => 0; case false => 0 }); case 1 => h2impl(3, 3) })) })
  def f1(x: Int, y: Int): Int = h2impl(0, f0((7 * 1), (7 / (-2))))
  def f2(x: Int, y: Int): Int = f1((((-2) != 1) match { case true => (1 - 2); case false => (-1) }), (h2impl(0, 3) * (false match { case true => (-1); case false => (-2) })))
  def f3(x: Int, y: Int): Int = f1(((7 match { case 0 => (-1); case 1 => (-1) }) + { val v855: Int = 1; (-2) }), x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), ((Tuple1[(-1)] match { case Tuple1[v708] => ((v708 == v708) match { case true => (-1) }) }) match { case 0 => (true match { case true => 0; case false => 0 }); case 1 => H2[3, 3] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[0, F0[H2, (7 * 1), SafeDiv[7, (-2)]]]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, (((-2) != 1) match { case true => (1 - 2); case false => (-1) }), (H2[0, 3] * (false match { case true => (-1); case false => (-2) }))]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, ((7 match { case 0 => (-1); case 1 => (-1) }) + (Tuple1[1] match { case Tuple1[v855] => ((v855 == v855) match { case true => (-2) }) })), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Stuck[7] + (-2))] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => H2[0, (Tuple1[Stuck[(-1)]] match { case Tuple1[a_2] => (Tuple1[Stuck[(-1)]] match { case Tuple1[a_3] => (Tuple1[Stuck[(-1)]] match { case Tuple1[a_4] => (Tuple1[Stuck[(-1)]] match { case Tuple1[a_5] => (Tuple1[Stuck[(-1)]] match { case Tuple1[a_6] => (Tuple1[Stuck[(-1)]] match { case Tuple1[a_7] => (Tuple1[Stuck[(-1)]] match { case Tuple1[a_8] => a_8 }) }) }) }) }) }) })] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
