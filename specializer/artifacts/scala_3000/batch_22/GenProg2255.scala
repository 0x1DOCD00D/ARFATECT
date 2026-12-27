package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2255:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false && true) match { case true => h2impl(3, (-1)); case false => (1 / 7) })) })
  def f1(x: Int, y: Int): Int = ((((-1) < (-2)) match { case true => f0((-2), 0); case false => 3 }) match { case 0 => (false match { case true => (0 / (-1)); case false => (true match { case true => 3; case false => (-1) }) }); case 1 => y; case w606 => 7 })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((1 / 0) % h2impl((-2), 3)) match { case 0 => y; case 1 => (h1model((-2)) match { case 0 => (2 % 0); case 1 => { val v699: Int = (-2); 0 }; case w948 => x }); case w386 => ((7 != (-2)) match { case true => f2(0, 1); case false => { val v504: Int = 0; 7 } }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), ((false && true) match { case true => H2[3, (-1)]; case false => SafeDiv[1, 7] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(((-1) < (-2)) match { case true => F0[H2, (-2), 0]; case false => 3 })] match { case Tuple1[0] => (false match { case true => SafeDiv[0, (-1)]; case false => (true match { case true => 3; case false => (-1) }) }); case Tuple1[1] => Y; case Tuple1[w606] => 7 }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[SafeDiv[1, 0], H2[(-2), 3]]] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[H1[(-2)]] match { case Tuple1[0] => SafeMod[2, 0]; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[v699] => ((v699 == v699) match { case true => 0 }) }); case Tuple1[w948] => X }); case Tuple1[w386] => ((7 != (-2)) match { case true => F2[0, 1]; case false => (Tuple1[0] match { case Tuple1[v504] => ((v504 == v504) match { case true => 7 }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[SafeMod[SafeDiv[1, 0], H2[(-2), 3]]] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[H1[(-2)]] match { case Tuple1[0] => SafeMod[2, 0]; case Tuple1[1] => 0; case Tuple1[w948_1] => 2 }); case Tuple1[w386_2] => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
