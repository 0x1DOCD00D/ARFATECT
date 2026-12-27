package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2039:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 * 2) * { val v372: Int = 2; 3 })) })
  def f1(x: Int, y: Int): Int = { val v399: Int = ((false match { case true => 3; case false => 0 }) % 3); (-1) }
  def f2(x: Int, y: Int): Int = (f0(h2impl(3, (-1)), (true match { case true => (-1); case false => 0 })) / y)
  def f3(x: Int, y: Int): Int = ({ val v62: Int = 0; v62 } - { val v237: Int = h1model(0); (3 match { case 0 => (-2); case 1 => 7 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((2 * 2) * (Tuple1[2] match { case Tuple1[v372] => ((v372 == v372) match { case true => 3 }) }))] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(false match { case true => 3; case false => 0 }), 3]] match { case Tuple1[v399] => ((v399 == v399) match { case true => (-1) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[F0[H2[3, (-1)], (true match { case true => (-1); case false => 0 })], Y]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[0] match { case Tuple1[v62] => ((v62 == v62) match { case true => v62 }) }) - (Tuple1[H1[0]] match { case Tuple1[v237] => ((v237 == v237) match { case true => (3 match { case 0 => (-2); case 1 => 7 }) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (0 - (Tuple1[H1[0]] match { case Tuple1[v237_1] => ((v237_1 == v237_1) match { case true => Stuck[3] }) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
