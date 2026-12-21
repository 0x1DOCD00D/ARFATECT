package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2338:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = { val v823: Int = y; x }
  def f2(x: Int, y: Int): Int = f1(y, y)
  def f3(x: Int, y: Int): Int = (((7 + 3) match { case 0 => x; case 1 => x }) match { case 0 => x; case 1 => ((-2) match { case 0 => f1(7, 0); case 1 => f1(3, 0); case w293 => h2impl(7, 2) }); case w790 => ((0 != (-2)) match { case true => x; case false => (2 match { case 0 => (-2); case 1 => 3 }) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v823] => X }
  type F2[X <: Int, Y <: Int] = F1[Y, Y]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((7 + 3) match { case 0 => X; case 1 => X })] match { case Tuple1[0] => X; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[0] => F1[7, 0]; case Tuple1[1] => F1[3, 0]; case Tuple1[w293] => H2[7, 2] }); case Tuple1[w790] => ((0 != (-2)) match { case true => X; case false => (2 match { case 0 => (-2); case 1 => 3 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Stuck[10]] match { case Tuple1[0] => 2; case Tuple1[1] => H2[7, 2]; case Tuple1[w790_1] => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
