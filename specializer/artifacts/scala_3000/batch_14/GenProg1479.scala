package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1479:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 * 0) * n)) })
  def f1(x: Int, y: Int): Int = { val v593: Int = h2impl(y, f0(7, 3)); ((true match { case true => (-2); case false => 3 }) / x) }
  def f2(x: Int, y: Int): Int = { val v611: Int = ((2 == 0) match { case true => (-1); case false => 0 }); ((false || false) match { case true => { val v886: Int = (-1); 1 }; case false => h1model((-2)) }) }
  def f3(x: Int, y: Int): Int = (((true match { case true => (-1); case false => 7 }) * ((-2) % 0)) / 0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((3 * 0) * N)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[Y, F0[7, 3]]] match { case Tuple1[v593] => ((v593 == v593) match { case true => SafeDiv[(true match { case true => (-2); case false => 3 }), X] }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((2 == 0) match { case true => (-1); case false => 0 })] match { case Tuple1[v611] => ((false || false) match { case true => (Tuple1[(-1)] match { case Tuple1[v886] => ((v886 == v886) match { case true => 1 }) }); case false => H1[(-2)] }) }
  type F3[X <: Int, Y <: Int] = SafeDiv[((true match { case true => (-1); case false => 7 }) * SafeMod[(-2), 0]), 0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeDiv[((-1) * SafeMod[(-2), 0]), 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
