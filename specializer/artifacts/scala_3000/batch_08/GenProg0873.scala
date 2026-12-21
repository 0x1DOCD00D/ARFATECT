package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0873:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (((true match { case true => 0; case false => 0 }) % x) - h1model(x))
  def f2(x: Int, y: Int): Int = ((!true) match { case true => x; case false => (y / { val v278: Int = 3; 7 }) })
  def f3(x: Int, y: Int): Int = (h2impl(f2(3, 0), h1model(2)) match { case 0 => f1((3 - (-2)), ((-2) match { case 0 => 0; case 1 => 2; case w501 => 1 })); case 1 => (y + (0 * 1)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (SafeMod[(true match { case true => 0; case false => 0 }), X] - H1[X])
  type F2[X <: Int, Y <: Int] <: Int = ![true] match { case true => X; case false => SafeDiv[Y, (Tuple1[3] match { case Tuple1[v278] => ((v278 == v278) match { case true => 7 }) })] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H2[F2[3, 0], H1[2]] match { case 0 => F1[H1, (3 - (-2)), (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w501] => 1 })]; case 1 => (Y + (0 * 1)) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = H2[0, H1[2]] match { case 0 => (0 - H1[5]); case 1 => (Y + 0) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
