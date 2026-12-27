package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1456:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((h2impl(3, 1) match { case 0 => 7; case 1 => 0 }) match { case 0 => (((-1) - 2) + 0); case 1 => (h2impl(3, 0) match { case 0 => 0; case 1 => (-2); case w925 => y }); case w718 => (true match { case true => { val v545: Int = 2; 3 }; case false => 0 }) })
  def f2(x: Int, y: Int): Int = { val v716: Int = (x match { case 0 => y; case 1 => 1; case w91 => { val v639: Int = 0; 0 } }); x }
  def f3(x: Int, y: Int): Int = h2impl(y, ({ val v407: Int = 0; 0 } / (false match { case true => 1; case false => 0 })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(H2[3, 1] match { case 0 => 7; case 1 => 0 })] match { case Tuple1[0] => (((-1) - 2) + 0); case Tuple1[1] => (Tuple1[H2[3, 0]] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w925] => Y }); case Tuple1[w718] => (true match { case true => (Tuple1[2] match { case Tuple1[v545] => ((v545 == v545) match { case true => 3 }) }); case false => 0 }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[X] match { case Tuple1[0] => Y; case Tuple1[1] => 1; case Tuple1[w91] => (Tuple1[0] match { case Tuple1[v639] => ((v639 == v639) match { case true => 0 }) }) })] match { case Tuple1[v716] => X }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[Y, SafeDiv[(Tuple1[0] match { case Tuple1[v407] => ((v407 == v407) match { case true => 0 }) }), (false match { case true => 1; case false => 0 })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, SafeDiv[0, 0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
