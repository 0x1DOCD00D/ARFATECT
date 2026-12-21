package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0560:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl(0, 2) / (3 / 1))) })
  def f1(x: Int, y: Int): Int = (-2)
  def f2(x: Int, y: Int): Int = f1((h2impl(1, (-1)) % x), x)
  def f3(x: Int, y: Int): Int = ((x - { val v282: Int = 2; (-2) }) + { val v361: Int = h2impl(7, 0); ((-1) match { case 0 => (-1); case 1 => 3 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), SafeDiv[H2[0, 2], SafeDiv[3, 1]]] }
  type F1[X <: Int, Y <: Int] = (-2)
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[SafeMod[H2[1, (-1)], X], X]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((X - (Tuple1[2] match { case Tuple1[v282] => ((v282 == v282) match { case true => (-2) }) })) + (Tuple1[H2[7, 0]] match { case Tuple1[v361] => ((v361 == v361) match { case true => ((-1) match { case 0 => (-1); case 1 => 3 }) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (4 + (Tuple1[H2[7, 0]] match { case Tuple1[v361_1] => ((v361_1 == v361_1) match { case true => Stuck[(-1)] }) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
