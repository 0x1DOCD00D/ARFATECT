package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1481:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v792: Int = (0 % 0); 0 }) })
  def f1(x: Int, y: Int): Int = (f0(0, (3 * 7)) * y)
  def f2(x: Int, y: Int): Int = f1(((3 match { case 0 => (-1); case 1 => 0; case w182 => (-1) }) match { case 0 => { val v843: Int = 1; 0 }; case 1 => y }), (x / h1model(7)))
  def f3(x: Int, y: Int): Int = h1model(f2((false match { case true => 1; case false => 2 }), f2(1, (-1))))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeMod[0, 0]] match { case Tuple1[v792] => ((v792 == v792) match { case true => 0 }) })] }
  type F1[X <: Int, Y <: Int] = (F0[0, (3 * 7)] * Y)
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[((Tuple1[3] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w182] => (-1) }) match { case 0 => (Tuple1[1] match { case Tuple1[v843] => ((v843 == v843) match { case true => 0 }) }); case 1 => Y }), SafeDiv[X, H1[7]]]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[F2[H1, (false match { case true => 1; case false => 2 }), F2[H1, 1, (-1)]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[(Tuple1[(Tuple1[Stuck[(-1)]] match { case Tuple1[x_1] => (Tuple1[SafeDiv[1, H1[7]]] match { case Tuple1[y_2] => ((y_2 == y_2) match { case true => (21 * y_2) }) }) })] match { case Tuple1[y_3] => (Tuple1[Stuck[(-1)]] match { case Tuple1[x_4] => (Tuple1[SafeDiv[2, H1[7]]] match { case Tuple1[y_5] => ((y_5 == y_5) match { case true => (21 * y_5) }) }) }) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
