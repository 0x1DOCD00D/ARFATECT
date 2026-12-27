package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1547:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(1)) })
  def f1(x: Int, y: Int): Int = { val v810: Int = (f0(7, 0) % ((-1) + 0)); ((1 == 0) match { case true => (-1); case false => h1model(7) }) }
  def f2(x: Int, y: Int): Int = { val v575: Int = { val v385: Int = y; ((-2) - (-2)) }; ((false && true) match { case true => ((-2) / 0); case false => (0 - 3) }) }
  def f3(x: Int, y: Int): Int = (((false match { case true => 7; case false => 7 }) match { case 0 => (true match { case true => (-1); case false => (-2) }); case 1 => f0(3, 0) }) - (x match { case 0 => (7 + 0); case 1 => x; case w91 => (false match { case true => 1; case false => 0 }) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[1]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[F0[H1, 7, 0], ((-1) + 0)]] match { case Tuple1[v810] => ((v810 == v810) match { case true => ((1 == 0) match { case true => (-1); case false => H1[7] }) }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[v385] => ((-2) - (-2)) })] match { case Tuple1[v575] => ((false && true) match { case true => SafeDiv[(-2), 0]; case false => (0 - 3) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (((false match { case true => 7; case false => 7 }) match { case 0 => (true match { case true => (-1); case false => (-2) }); case 1 => F0[H1, 3, 0] }) - (Tuple1[X] match { case Tuple1[0] => (7 + 0); case Tuple1[1] => X; case Tuple1[w91] => (false match { case true => 1; case false => 0 }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Stuck[7] - 0)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
