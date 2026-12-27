package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0379:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = ((x - x) + { val v987: Int = (true match { case true => 2; case false => 2 }); y })
  def f3(x: Int, y: Int): Int = f0(3, ({ val v420: Int = 0; 2 } / { val v233: Int = (-1); 0 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] = ((X - X) + (Tuple1[(true match { case true => 2; case false => 2 })] match { case Tuple1[v987] => Y }))
  type F3[X <: Int, Y <: Int] = F0[3, SafeDiv[(Tuple1[0] match { case Tuple1[v420] => ((v420 == v420) match { case true => 2 }) }), (Tuple1[(-1)] match { case Tuple1[v233] => ((v233 == v233) match { case true => 0 }) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[SafeDiv[2, 0]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => a_1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
