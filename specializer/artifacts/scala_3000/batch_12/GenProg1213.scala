package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1213:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = { val v641: Int = ((1 < 0) match { case true => 0; case false => (false match { case true => (-2); case false => (-2) }) }); 7 }
  def f2(x: Int, y: Int): Int = ((x < f0(2, (-2))) match { case true => x; case false => 7 })
  def f3(x: Int, y: Int): Int = { val v589: Int = (y % 0); y }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[((1 < 0) match { case true => 0; case false => (false match { case true => (-2); case false => (-2) }) })] match { case Tuple1[v641] => 7 }
  type F2[X <: Int, Y <: Int] <: Int = (X < F0[2, (-2)]) match { case true => X; case false => 7 }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[Y, 0]] match { case Tuple1[v589] => ((v589 == v589) match { case true => Y }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeMod[Y, 0]] match { case Tuple1[v589_1] => ((v589_1 == v589_1) match { case true => Y }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
