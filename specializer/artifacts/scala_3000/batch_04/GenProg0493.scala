package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0493:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v61: Int = (-2); 0 } match { case 0 => 3; case 1 => { val v444: Int = (-2); 2 }; case w375 => n })) })
  def f1(x: Int, y: Int): Int = f0(0, { val v405: Int = ((-2) % 0); 2 })
  def f2(x: Int, y: Int): Int = h1model((y match { case 0 => 0; case 1 => f1((-1), (-2)) }))
  def f3(x: Int, y: Int): Int = ((2 % (0 / 0)) / h1model(((-2) / 7)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[(-2)] match { case Tuple1[v61] => ((v61 == v61) match { case true => 0 }) })] match { case Tuple1[0] => 3; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[v444] => ((v444 == v444) match { case true => 2 }) }); case Tuple1[w375] => N })] }
  type F1[X <: Int, Y <: Int] = F0[0, (Tuple1[SafeMod[(-2), 0]] match { case Tuple1[v405] => ((v405 == v405) match { case true => 2 }) })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Y match { case 0 => 0; case 1 => F1[(-1), (-2)] })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[SafeMod[2, SafeDiv[0, 0]], H1[SafeDiv[(-2), 7]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[SafeMod[2, SafeDiv[0, 0]], H1[0]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
