package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2564:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(1) match { case 0 => (false match { case true => 2; case false => (-2) }); case 1 => a; case w891 => (false match { case true => (-2); case false => 3 }) })) })
  def f1(x: Int, y: Int): Int = ((((-2) - 2) == 0) match { case true => h1model((2 % 1)); case false => ((0 % 7) match { case 0 => x; case 1 => (0 + 7); case w559 => h2impl(1, 0) }) })
  def f2(x: Int, y: Int): Int = (h1model({ val v92: Int = (-2); (-1) }) match { case 0 => h2impl(y, h1model(0)); case 1 => ((false match { case true => 2; case false => 2 }) * 3) })
  def f3(x: Int, y: Int): Int = ((f2(0, 0) <= y) match { case true => (f1(7, 3) + { val v85: Int = (-2); (-1) }); case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[1]] match { case Tuple1[0] => (false match { case true => 2; case false => (-2) }); case Tuple1[1] => A; case Tuple1[w891] => (false match { case true => (-2); case false => 3 }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (((-2) - 2) == 0) match { case true => H1[SafeMod[2, 1]]; case false => (Tuple1[SafeMod[0, 7]] match { case Tuple1[0] => X; case Tuple1[1] => (0 + 7); case Tuple1[w559] => H2[1, 0] }) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H1[(Tuple1[(-2)] match { case Tuple1[v92] => ((v92 == v92) match { case true => (-1) }) })] match { case 0 => H2[Y, H1[0]]; case 1 => ((false match { case true => 2; case false => 2 }) * 3) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F2[H1, H2, 0, 0] <= Y) match { case true => (F1[H1, H2, 7, 3] + (Tuple1[(-2)] match { case Tuple1[v85] => ((v85 == v85) match { case true => (-1) }) })); case false => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = ((H1[(-1)] match { case 0 => H2[0, H1[0]]; case 1 => 6 }) <= Y) match { case true => (7 + (-1)); case false => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
