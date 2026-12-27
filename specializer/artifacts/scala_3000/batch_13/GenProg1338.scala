package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1338:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(3) - h1model(0))) })
  def f1(x: Int, y: Int): Int = (x + ({ val v577: Int = 0; 3 } match { case 0 => y; case 1 => (-2); case w472 => (true match { case true => 1; case false => 0 }) }))
  def f2(x: Int, y: Int): Int = f1(({ val v384: Int = 1; 7 } match { case 0 => x; case 1 => (0 * 0); case w226 => (3 match { case 0 => 0; case 1 => 1 }) }), x)
  def f3(x: Int, y: Int): Int = ((x % x) * f2(0, (2 / 3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[3] - H1[0])] }
  type F1[X <: Int, Y <: Int] = (X + (Tuple1[(Tuple1[0] match { case Tuple1[v577] => ((v577 == v577) match { case true => 3 }) })] match { case Tuple1[0] => Y; case Tuple1[1] => (-2); case Tuple1[w472] => (true match { case true => 1; case false => 0 }) }))
  type F2[X <: Int, Y <: Int] = F1[(Tuple1[(Tuple1[1] match { case Tuple1[v384] => ((v384 == v384) match { case true => 7 }) })] match { case Tuple1[0] => X; case Tuple1[1] => (0 * 0); case Tuple1[w226] => (3 match { case 0 => 0; case 1 => 1 }) }), X]
  type F3[X <: Int, Y <: Int] = (SafeMod[X, X] * F2[0, SafeDiv[2, 3]])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (0 * (Tuple1[Stuck[3]] match { case Tuple1[x_1] => (x_1 + 1) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
