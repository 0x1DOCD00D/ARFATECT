package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2613:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (f1(1, x) / ((true && true) match { case true => (3 match { case 0 => 0; case 1 => 2; case w407 => 0 }); case false => 0 }))
  def f3(x: Int, y: Int): Int = (((7 <= 3) match { case true => (0 * 0); case false => x }) + { val v57: Int = (1 / 0); f0((-2), 0) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] = SafeDiv[F1[1, X], ((true && true) match { case true => (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w407] => 0 }); case false => 0 })]
  type F3[X <: Int, Y <: Int] = (((7 <= 3) match { case true => (0 * 0); case false => X }) + (Tuple1[SafeDiv[1, 0]] match { case Tuple1[v57] => ((v57 == v57) match { case true => F0[(-2), 0] }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (2 + (Tuple1[SafeDiv[1, 0]] match { case Tuple1[v57_1] => ((v57_1 == v57_1) match { case true => 0 }) }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
