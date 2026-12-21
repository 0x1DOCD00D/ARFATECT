package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1137:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = (((1 match { case 0 => 0; case 1 => (-1); case w916 => (-1) }) match { case 0 => { val v194: Int = 0; 7 }; case 1 => (false match { case true => 7; case false => 0 }); case w264 => (-1) }) + y)
  def f2(x: Int, y: Int): Int = ((-2) / x)
  def f3(x: Int, y: Int): Int = h2impl(y, (0 / (3 / 7)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[(Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w916] => (-1) })] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[v194] => ((v194 == v194) match { case true => 7 }) }); case Tuple1[1] => (false match { case true => 7; case false => 0 }); case Tuple1[w264] => (-1) }) + Y)
  type F2[X <: Int, Y <: Int] = SafeDiv[(-2), X]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[Y, SafeDiv[0, SafeDiv[3, 7]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, SafeDiv[0, 0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
