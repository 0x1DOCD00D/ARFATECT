package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0098:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0(x, (y match { case 0 => (false match { case true => 1; case false => 0 }); case 1 => y; case w762 => 1 }))
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = (h2impl(0, h1model(2)) % ({ val v699: Int = 7; 2 } % { val v557: Int = (-2); (-2) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = F0[X, (Tuple1[Y] match { case Tuple1[0] => (false match { case true => 1; case false => 0 }); case Tuple1[1] => Y; case Tuple1[w762] => 1 })]
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H2[0, H1[2]], SafeMod[(Tuple1[7] match { case Tuple1[v699] => ((v699 == v699) match { case true => 2 }) }), (Tuple1[(-2)] match { case Tuple1[v557] => ((v557 == v557) match { case true => (-2) }) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[H2[0, H1[2]], 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
