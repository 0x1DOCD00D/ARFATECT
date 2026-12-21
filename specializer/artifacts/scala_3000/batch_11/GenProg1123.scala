package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1123:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 % 2) - h1model(0))) })
  def f1(x: Int, y: Int): Int = (((false match { case true => 2; case false => (-1) }) == (false match { case true => 3; case false => (-2) })) match { case true => 3; case false => ((0 == 0) match { case true => (true match { case true => (-1); case false => 0 }); case false => x }) })
  def f2(x: Int, y: Int): Int = (f0((-1), h1model(2)) match { case 0 => ((0 == 3) match { case true => (-2); case false => x }); case 1 => x; case w970 => (f0(1, 0) + (false match { case true => (-2); case false => 0 })) })
  def f3(x: Int, y: Int): Int = ({ val v986: Int = h2impl(1, 3); (1 match { case 0 => 2; case 1 => 3 }) } % ((0 / (-1)) match { case 0 => 0; case 1 => (7 % 0); case w648 => (true match { case true => 2; case false => 0 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (SafeMod[0, 2] - H1[0])] }
  type F1[X <: Int, Y <: Int] <: Int = ((false match { case true => 2; case false => (-1) }) == (false match { case true => 3; case false => (-2) })) match { case true => 3; case false => ((0 == 0) match { case true => (true match { case true => (-1); case false => 0 }); case false => X }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1, (-1), H1[2]]] match { case Tuple1[0] => ((0 == 3) match { case true => (-2); case false => X }); case Tuple1[1] => X; case Tuple1[w970] => (F0[H1, 1, 0] + (false match { case true => (-2); case false => 0 })) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[H2[1, 3]] match { case Tuple1[v986] => ((v986 == v986) match { case true => (1 match { case 0 => 2; case 1 => 3 }) }) }), (Tuple1[SafeDiv[0, (-1)]] match { case Tuple1[0] => 0; case Tuple1[1] => SafeMod[7, 0]; case Tuple1[w648] => (true match { case true => 2; case false => 0 }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[(Tuple1[H2[1, 3]] match { case Tuple1[v986_1] => ((v986_1 == v986_1) match { case true => 3 }) }), 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
