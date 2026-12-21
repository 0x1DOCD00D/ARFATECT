package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1705:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((((-2) match { case 0 => (-1); case 1 => 7 }) <= x) match { case true => (((-1) match { case 0 => (-1); case 1 => 0; case w353 => 0 }) * { val v429: Int = 7; 0 }); case false => ((false match { case true => 1; case false => 0 }) - (-2)) })
  def f3(x: Int, y: Int): Int = f2({ val v0: Int = h2impl(7, 3); (0 / (-1)) }, 3)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = (((-2) match { case 0 => (-1); case 1 => 7 }) <= X) match { case true => ((Tuple1[(-1)] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w353] => 0 }) * (Tuple1[7] match { case Tuple1[v429] => ((v429 == v429) match { case true => 0 }) })); case false => ((false match { case true => 1; case false => 0 }) - (-2)) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[(Tuple1[H2[7, 3]] match { case Tuple1[v0] => ((v0 == v0) match { case true => SafeDiv[0, (-1)] }) }), 3]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[7, 3]] match { case Tuple1[v0_1] => ((v0_1 == v0_1) match { case true => 0 }) })] match { case Tuple1[x_2] => ((Stuck[(-2)] <= x_2) match { case true => 0; case false => 2 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
