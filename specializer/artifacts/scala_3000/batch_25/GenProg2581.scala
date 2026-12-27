package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2581:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = h2impl((0 * (1 * 7)), y)
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ({ val v944: Int = (2 match { case 0 => 1; case 1 => 2 }); x } match { case 0 => ({ val v116: Int = 7; 3 } match { case 0 => { val v584: Int = (-2); 2 }; case 1 => x; case w384 => (-2) }); case 1 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(0 * (1 * 7)), Y]
  type F2[X <: Int, Y <: Int] = X
  type F3[X <: Int, Y <: Int] <: Int = (Tuple1[(2 match { case 0 => 1; case 1 => 2 })] match { case Tuple1[v944] => X }) match { case 0 => (Tuple1[(Tuple1[7] match { case Tuple1[v116] => ((v116 == v116) match { case true => 3 }) })] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v584] => ((v584 == v584) match { case true => 2 }) }); case Tuple1[1] => X; case Tuple1[w384] => (-2) }); case 1 => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Tuple1[Stuck[2]] match { case Tuple1[v944_1] => 2 }) match { case 0 => (-2); case 1 => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
