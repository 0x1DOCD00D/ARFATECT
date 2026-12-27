package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1779:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v877: Int = (-1); ((-2) % 1) }) })
  def f1(x: Int, y: Int): Int = h2impl(((2 % 2) % { val v793: Int = 2; 3 }), (h2impl(0, 7) - (3 / 0)))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = { val v194: Int = h1model(((-2) match { case 0 => 2; case 1 => 0 })); 7 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(-1)] match { case Tuple1[v877] => ((v877 == v877) match { case true => SafeMod[(-2), 1] }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[SafeMod[SafeMod[2, 2], (Tuple1[2] match { case Tuple1[v793] => ((v793 == v793) match { case true => 3 }) })], (H2[0, 7] - SafeDiv[3, 0])]
  type F2[X <: Int, Y <: Int] = 0
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[((-2) match { case 0 => 2; case 1 => 0 })]] match { case Tuple1[v194] => ((v194 == v194) match { case true => 7 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[Stuck[(-2)]]] match { case Tuple1[v194_1] => ((v194_1 == v194_1) match { case true => 7 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
