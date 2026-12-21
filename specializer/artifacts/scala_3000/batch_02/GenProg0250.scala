package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0250:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = { val v11: Int = (h2impl(0, (-1)) / ((-1) / 2)); ((-2) match { case 0 => (1 match { case 0 => (-1); case 1 => 3 }); case 1 => (0 % 0); case w83 => w83 }) }
  def f2(x: Int, y: Int): Int = f1({ val v613: Int = (3 - 2); 7 }, y)
  def f3(x: Int, y: Int): Int = h2impl((f1(0, (-2)) match { case 0 => (-2); case 1 => y; case w274 => x }), x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[H2[0, (-1)], SafeDiv[(-1), 2]]] match { case Tuple1[v11] => ((v11 == v11) match { case true => (Tuple1[(-2)] match { case Tuple1[0] => (1 match { case 0 => (-1); case 1 => 3 }); case Tuple1[1] => SafeMod[0, 0]; case Tuple1[w83] => w83 }) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, (Tuple1[(3 - 2)] match { case Tuple1[v613] => ((v613 == v613) match { case true => 7 }) }), Y]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[F1[H2, 0, (-2)]] match { case Tuple1[0] => (-2); case Tuple1[1] => Y; case Tuple1[w274] => X }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(Tuple1[(Tuple1[SafeDiv[H2[0, (-1)], 0]] match { case Tuple1[v11_1] => ((v11_1 == v11_1) match { case true => (-2) }) })] match { case Tuple1[0] => (-2); case Tuple1[1] => Y; case Tuple1[w274_2] => 2 }), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
