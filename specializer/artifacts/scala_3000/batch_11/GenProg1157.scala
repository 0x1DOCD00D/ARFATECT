package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1157:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n + (false match { case true => (-1); case false => 3 }))) })
  def f1(x: Int, y: Int): Int = ({ val v473: Int = x; { val v749: Int = 2; 3 } } match { case 0 => 7; case 1 => 7; case w391 => h2impl(((-1) / 0), 7) })
  def f2(x: Int, y: Int): Int = (((1 == 0) || ((-1) == 7)) match { case true => h1model(h1model(0)); case false => (0 * f0(1, 0)) })
  def f3(x: Int, y: Int): Int = (({ val v424: Int = 1; 0 } <= (1 / 3)) match { case true => f2((3 / 0), (1 match { case 0 => (-1); case 1 => 0; case w847 => 0 })); case false => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (N + (false match { case true => (-1); case false => 3 }))] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[X] match { case Tuple1[v473] => (Tuple1[2] match { case Tuple1[v749] => ((v749 == v749) match { case true => 3 }) }) })] match { case Tuple1[0] => 7; case Tuple1[1] => 7; case Tuple1[w391] => H2[SafeDiv[(-1), 0], 7] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((1 == 0) || ((-1) == 7)) match { case true => H1[H1[0]]; case false => (0 * F0[1, 0]) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[v424] => ((v424 == v424) match { case true => 0 }) }) <= SafeDiv[1, 3]) match { case true => F2[H1, SafeDiv[3, 0], (Tuple1[1] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w847] => 0 })]; case false => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeDiv[3, 0]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => 0 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
