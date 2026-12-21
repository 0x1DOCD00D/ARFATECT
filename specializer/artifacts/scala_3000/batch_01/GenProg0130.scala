package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0130:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(0) match { case 0 => n; case 1 => a; case w575 => { val v452: Int = (-1); 2 } })) })
  def f1(x: Int, y: Int): Int = 2
  def f2(x: Int, y: Int): Int = ((1 match { case 0 => 0; case 1 => (0 - 0); case w946 => w946 }) / f0(2, ((-2) - 1)))
  def f3(x: Int, y: Int): Int = (((1 / 3) < (2 % 0)) match { case true => 2; case false => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[0]] match { case Tuple1[0] => N; case Tuple1[1] => A; case Tuple1[w575] => (Tuple1[(-1)] match { case Tuple1[v452] => ((v452 == v452) match { case true => 2 }) }) })] }
  type F1[X <: Int, Y <: Int] = 2
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => (0 - 0); case Tuple1[w946] => w946 }), F0[H1, 2, ((-2) - 1)]]
  type F3[X <: Int, Y <: Int] <: Int = (SafeDiv[1, 3] < SafeMod[2, 0]) match { case true => 2; case false => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (0 < SafeMod[2, 0]) match { case true => 2; case false => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
