package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1164:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = ((f0(2, (-1)) match { case 0 => (3 match { case 0 => 0; case 1 => 3 }); case 1 => f0(7, 0) }) match { case 0 => ({ val v485: Int = 0; 0 } match { case 0 => (0 + 7); case 1 => y }); case 1 => f0((7 % (-2)), (true match { case true => 0; case false => 0 })); case w609 => ((true && true) match { case true => 1; case false => 0 }) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (f2(y, f1(1, (-2))) + f1(((-2) + 1), h2impl((-1), 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(F0[2, (-1)] match { case 0 => (3 match { case 0 => 0; case 1 => 3 }); case 1 => F0[7, 0] })] match { case Tuple1[0] => ((Tuple1[0] match { case Tuple1[v485] => ((v485 == v485) match { case true => 0 }) }) match { case 0 => (0 + 7); case 1 => Y }); case Tuple1[1] => F0[SafeMod[7, (-2)], (true match { case true => 0; case false => 0 })]; case Tuple1[w609] => ((true && true) match { case true => 1; case false => 0 }) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (F2[Y, F1[1, (-2)]] + F1[((-2) + 1), H2[(-1), 0]])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((Tuple1[(Tuple1[Stuck[(-1)]] match { case Tuple1[0] => 7; case Tuple1[1] => (-1); case Tuple1[w609_1] => 1 })] match { case Tuple1[y_2] => y_2 }) + (Tuple1[H2[(-1), 0]] match { case Tuple1[y_3] => ((y_3 == y_3) match { case true => (Tuple1[Stuck[(-1)]] match { case Tuple1[0] => 7; case Tuple1[1] => (-1); case Tuple1[w609_4] => 1 }) }) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
