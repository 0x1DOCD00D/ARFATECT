package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2309:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v859: Int = 7; (3 % 3) }) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = (f0({ val v64: Int = 0; 1 }, (7 % 0)) match { case 0 => (y match { case 0 => h2impl(2, 0); case 1 => x }); case 1 => (f1(2, 1) match { case 0 => x; case 1 => (3 * 0) }) })
  def f3(x: Int, y: Int): Int = (x * (f1((-1), 7) / (true match { case true => 0; case false => (-2) })))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[7] match { case Tuple1[v859] => ((v859 == v859) match { case true => SafeMod[3, 3] }) })] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = F0[(Tuple1[0] match { case Tuple1[v64] => ((v64 == v64) match { case true => 1 }) }), SafeMod[7, 0]] match { case 0 => (Y match { case 0 => H2[2, 0]; case 1 => X }); case 1 => (F1[2, 1] match { case 0 => X; case 1 => (3 * 0) }) }
  type F3[X <: Int, Y <: Int] = (X * SafeDiv[F1[(-1), 7], (true match { case true => 0; case false => (-2) })])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (2 * SafeDiv[7, 0])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
