package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2962:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v792: Int = 0; { val v238: Int = (-1); 2 } }) })
  def f1(x: Int, y: Int): Int = f0(((3 + 2) match { case 0 => ((-1) % 0); case 1 => y }), ((3 == 1) match { case true => (0 % 7); case false => x }))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = { val v163: Int = 0; (y % 0) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[0] match { case Tuple1[v792] => ((v792 == v792) match { case true => (Tuple1[(-1)] match { case Tuple1[v238] => ((v238 == v238) match { case true => 2 }) }) }) })] }
  type F1[X <: Int, Y <: Int] = F0[((3 + 2) match { case 0 => SafeMod[(-1), 0]; case 1 => Y }), ((3 == 1) match { case true => SafeMod[0, 7]; case false => X })]
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[v163] => ((v163 == v163) match { case true => SafeMod[Y, 0] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[Y, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
