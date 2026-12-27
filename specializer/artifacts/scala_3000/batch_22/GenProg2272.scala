package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2272:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 < (-2)) match { case true => (true match { case true => (-2); case false => (-2) }); case false => a })) })
  def f1(x: Int, y: Int): Int = h2impl(0, y)
  def f2(x: Int, y: Int): Int = f1(({ val v630: Int = 1; 7 } % (true match { case true => (-1); case false => 3 })), ((7 match { case 0 => (-2); case 1 => 1; case w383 => 0 }) + ((-1) + 2)))
  def f3(x: Int, y: Int): Int = h2impl((f0(0, 0) * (0 % 0)), ({ val v367: Int = 0; (-2) } % y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((2 < (-2)) match { case true => (true match { case true => (-2); case false => (-2) }); case false => A })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[0, Y]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, SafeMod[(Tuple1[1] match { case Tuple1[v630] => ((v630 == v630) match { case true => 7 }) }), (true match { case true => (-1); case false => 3 })], ((Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 1; case Tuple1[w383] => 0 }) + ((-1) + 2))]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(F0[0, 0] * SafeMod[0, 0]), SafeMod[(Tuple1[0] match { case Tuple1[v367] => ((v367 == v367) match { case true => (-2) }) }), Y]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(0 * SafeMod[0, 0]), SafeMod[(-2), Y]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
