package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0997:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 - 7) % (true match { case true => 0; case false => 3 }))) })
  def f1(x: Int, y: Int): Int = ((x match { case 0 => { val v638: Int = (-1); 2 }; case 1 => y; case w886 => x }) * y)
  def f2(x: Int, y: Int): Int = ((((-1) <= 0) match { case true => (0 % 0); case false => 7 }) match { case 0 => ((false match { case true => 7; case false => (-2) }) * 3); case 1 => y; case w392 => y })
  def f3(x: Int, y: Int): Int = (x % 0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[(1 - 7), (true match { case true => 0; case false => 3 })]] }
  type F1[X <: Int, Y <: Int] = ((Tuple1[X] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[v638] => ((v638 == v638) match { case true => 2 }) }); case Tuple1[1] => Y; case Tuple1[w886] => X }) * Y)
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(((-1) <= 0) match { case true => SafeMod[0, 0]; case false => 7 })] match { case Tuple1[0] => ((false match { case true => 7; case false => (-2) }) * 3); case Tuple1[1] => Y; case Tuple1[w392] => Y }
  type F3[X <: Int, Y <: Int] = SafeMod[X, 0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[2, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
