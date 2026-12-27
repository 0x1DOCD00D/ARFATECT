package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1327:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 * 0) match { case 0 => a; case 1 => (0 match { case 0 => (-2); case 1 => 1; case w526 => 2 }) })) })
  def f1(x: Int, y: Int): Int = (x / ({ val v328: Int = 2; 0 } match { case 0 => ((-1) match { case 0 => 3; case 1 => 1 }); case 1 => 1 }))
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = { val v97: Int = h1model((1 match { case 0 => (-2); case 1 => (-1) })); ((2 != 7) match { case true => f1((-2), (-1)); case false => v97 }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((0 * 0) match { case 0 => A; case 1 => (Tuple1[0] match { case Tuple1[0] => (-2); case Tuple1[1] => 1; case Tuple1[w526] => 2 }) })] }
  type F1[X <: Int, Y <: Int] = SafeDiv[X, ((Tuple1[2] match { case Tuple1[v328] => ((v328 == v328) match { case true => 0 }) }) match { case 0 => ((-1) match { case 0 => 3; case 1 => 1 }); case 1 => 1 })]
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[(1 match { case 0 => (-2); case 1 => (-1) })]] match { case Tuple1[v97] => ((v97 == v97) match { case true => ((2 != 7) match { case true => F1[(-2), (-1)]; case false => v97 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[(-1)]] match { case Tuple1[v97_1] => ((v97_1 == v97_1) match { case true => SafeDiv[(-2), Stuck[(-1)]] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
