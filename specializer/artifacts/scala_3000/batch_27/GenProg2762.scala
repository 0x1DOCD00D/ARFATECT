package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2762:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = (7 / ((false || true) match { case true => h2impl(2, 0); case false => (0 % 0) }))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = { val v401: Int = ((0 == 7) match { case true => { val v409: Int = (-1); (-1) }; case false => { val v992: Int = (-1); 0 } }); ((0 / 0) / ((-2) % 1)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[7, ((false || true) match { case true => H2[2, 0]; case false => SafeMod[0, 0] })]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((0 == 7) match { case true => (Tuple1[(-1)] match { case Tuple1[v409] => ((v409 == v409) match { case true => (-1) }) }); case false => (Tuple1[(-1)] match { case Tuple1[v992] => ((v992 == v992) match { case true => 0 }) }) })] match { case Tuple1[v401] => SafeDiv[SafeDiv[0, 0], SafeMod[(-2), 1]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[SafeDiv[0, 0], 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
