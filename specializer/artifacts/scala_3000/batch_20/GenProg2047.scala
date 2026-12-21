package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2047:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => (-2); case false => 0 }) % (true match { case true => 1; case false => 2 }))) })
  def f1(x: Int, y: Int): Int = (((1 <= 2) match { case true => (true match { case true => (-1); case false => (-1) }); case false => (2 + 0) }) % (y * h1model(7)))
  def f2(x: Int, y: Int): Int = ((-2) match { case 0 => x; case 1 => x; case w316 => x })
  def f3(x: Int, y: Int): Int = ((3 == (0 % 0)) match { case true => y; case false => ((false match { case true => 0; case false => (-1) }) - (3 * (-2))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[(false match { case true => (-2); case false => 0 }), (true match { case true => 1; case false => 2 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[((1 <= 2) match { case true => (true match { case true => (-1); case false => (-1) }); case false => (2 + 0) }), (Y * H1[7])]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(-2)] match { case Tuple1[0] => X; case Tuple1[1] => X; case Tuple1[w316] => X }
  type F3[X <: Int, Y <: Int] <: Int = (3 == SafeMod[0, 0]) match { case true => Y; case false => ((false match { case true => 0; case false => (-1) }) - (3 * (-2))) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (3 == SafeMod[0, 0]) match { case true => Y; case false => 5 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
