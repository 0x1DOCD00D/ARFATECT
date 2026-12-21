package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0639:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0(0, ((7 % 0) match { case 0 => (true match { case true => 0; case false => 3 }); case 1 => y; case w84 => (-2) }))
  def f2(x: Int, y: Int): Int = { val v631: Int = (-1); (f0(2, 3) * (false match { case true => (-1); case false => 2 })) }
  def f3(x: Int, y: Int): Int = (((3 != 2) match { case true => f1(0, 3); case false => (false match { case true => (-2); case false => 0 }) }) match { case 0 => ((0 == 0) match { case true => h1model(2); case false => (false match { case true => 2; case false => 0 }) }); case 1 => ((!false) match { case true => (false match { case true => (-1); case false => 7 }); case false => (0 * (-1)) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = F0[0, (Tuple1[SafeMod[7, 0]] match { case Tuple1[0] => (true match { case true => 0; case false => 3 }); case Tuple1[1] => Y; case Tuple1[w84] => (-2) })]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(-1)] match { case Tuple1[v631] => ((v631 == v631) match { case true => (F0[2, 3] * (false match { case true => (-1); case false => 2 })) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((3 != 2) match { case true => F1[0, 3]; case false => (false match { case true => (-2); case false => 0 }) }) match { case 0 => ((0 == 0) match { case true => H1[2]; case false => (false match { case true => 2; case false => 0 }) }); case 1 => (![false] match { case true => (false match { case true => (-1); case false => 7 }); case false => (0 * (-1)) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (Tuple1[(Tuple1[SafeMod[7, 0]] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w84_1] => (-2) })] match { case Tuple1[a_2] => a_2 }) match { case 0 => H1[2]; case 1 => 7 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
