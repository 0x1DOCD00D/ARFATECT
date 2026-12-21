package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1467:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = h2impl((y match { case 0 => x; case 1 => 7 }), (x match { case 0 => (true match { case true => 7; case false => 1 }); case 1 => f0(0, (-2)); case w471 => h2impl(3, 0) }))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = { val v274: Int = x; ((3 == 2) match { case true => x; case false => (1 % 0) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Y match { case 0 => X; case 1 => 7 }), (Tuple1[X] match { case Tuple1[0] => (true match { case true => 7; case false => 1 }); case Tuple1[1] => F0[0, (-2)]; case Tuple1[w471] => H2[3, 0] })]
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v274] => ((3 == 2) match { case true => X; case false => SafeMod[1, 0] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[1, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
