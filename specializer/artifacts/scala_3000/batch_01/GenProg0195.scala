package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0195:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false || true) match { case true => h2impl(7, 0); case false => ((-1) / (-2)) })) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => f0((0 match { case 0 => 1; case 1 => 3 }), (2 % (-1))); case 1 => (-2); case w918 => w918 })
  def f2(x: Int, y: Int): Int = f0(h2impl(y, (false match { case true => 0; case false => (-1) })), x)
  def f3(x: Int, y: Int): Int = { val v960: Int = y; h1model((false match { case true => 0; case false => 7 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), ((false || true) match { case true => H2[7, 0]; case false => SafeDiv[(-1), (-2)] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => F0[H2, (0 match { case 0 => 1; case 1 => 3 }), SafeMod[2, (-1)]]; case Tuple1[1] => (-2); case Tuple1[w918] => w918 }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, H2[Y, (false match { case true => 0; case false => (-1) })], X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v960] => H1[(false match { case true => 0; case false => 7 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
