package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2771:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model({ val v178: Int = (-1); (-2) })) })
  def f1(x: Int, y: Int): Int = ((true && false) match { case true => 3; case false => { val v141: Int = x; ((-1) + 1) } })
  def f2(x: Int, y: Int): Int = ((false match { case true => f1((-1), 1); case false => y }) - 2)
  def f3(x: Int, y: Int): Int = ((-2) % ((false && false) match { case true => (0 + 2); case false => ((-1) match { case 0 => 7; case 1 => 2 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[(-1)] match { case Tuple1[v178] => ((v178 == v178) match { case true => (-2) }) })]] }
  type F1[X <: Int, Y <: Int] <: Int = (true && false) match { case true => 3; case false => (Tuple1[X] match { case Tuple1[v141] => ((-1) + 1) }) }
  type F2[X <: Int, Y <: Int] = ((false match { case true => F1[(-1), 1]; case false => Y }) - 2)
  type F3[X <: Int, Y <: Int] = SafeMod[(-2), ((false && false) match { case true => (0 + 2); case false => ((-1) match { case 0 => 7; case 1 => 2 }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[(-2), Stuck[(-1)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
