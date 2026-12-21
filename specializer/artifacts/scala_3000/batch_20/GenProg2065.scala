package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2065:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((false match { case true => (-2); case false => (-2) }), 1)) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (((2 <= (-2)) || (0 <= 0)) match { case true => y; case false => (x * 2) })
  def f3(x: Int, y: Int): Int = ((!((-2) < 0)) match { case true => { val v427: Int = y; x }; case false => ((3 match { case 0 => 3; case 1 => 3 }) + 7) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(false match { case true => (-2); case false => (-2) }), 1]] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = ((2 <= (-2)) || (0 <= 0)) match { case true => Y; case false => (X * 2) }
  type F3[X <: Int, Y <: Int] <: Int = ![((-2) < 0)] match { case true => (Tuple1[Y] match { case Tuple1[v427] => X }); case false => ((3 match { case 0 => 3; case 1 => 3 }) + 7) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Stuck[3] + 7)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
