package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0202:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model({ val v74: Int = 1; 7 })) })
  def f1(x: Int, y: Int): Int = f0(x, (0 match { case 0 => (false match { case true => 0; case false => 3 }); case 1 => (0 * 0); case w373 => (7 % 3) }))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = { val v38: Int = { val v22: Int = 0; h1model(7) }; ((2 == (-2)) match { case true => (2 * (-1)); case false => (0 % 3) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[1] match { case Tuple1[v74] => ((v74 == v74) match { case true => 7 }) })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, X, (Tuple1[0] match { case Tuple1[0] => (false match { case true => 0; case false => 3 }); case Tuple1[1] => (0 * 0); case Tuple1[w373] => SafeMod[7, 3] })]
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[0] match { case Tuple1[v22] => ((v22 == v22) match { case true => H1[7] }) })] match { case Tuple1[v38] => ((2 == (-2)) match { case true => (2 * (-1)); case false => SafeMod[0, 3] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[7]] match { case Tuple1[v38_1] => ((v38_1 == v38_1) match { case true => 0 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
