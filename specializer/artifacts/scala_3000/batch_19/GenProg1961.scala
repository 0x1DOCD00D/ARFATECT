package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1961:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 + 1) * (2 match { case 0 => 2; case 1 => 1; case w245 => 3 }))) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = f1(3, x)
  def f3(x: Int, y: Int): Int = { val v513: Int = 0; f2(((-1) match { case 0 => (-2); case 1 => (-2) }), (0 match { case 0 => 3; case 1 => (-1) })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((3 + 1) * (Tuple1[2] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w245] => 3 }))] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] = F1[3, X]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[v513] => ((v513 == v513) match { case true => F2[((-1) match { case 0 => (-2); case 1 => (-2) }), (0 match { case 0 => 3; case 1 => (-1) })] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Stuck[(-1)]] match { case Tuple1[x_1] => x_1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
