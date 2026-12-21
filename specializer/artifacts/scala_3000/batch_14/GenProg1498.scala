package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1498:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a * 3)) })
  def f1(x: Int, y: Int): Int = h1model(y)
  def f2(x: Int, y: Int): Int = 3
  def f3(x: Int, y: Int): Int = f1((f2((-2), 3) match { case 0 => (0 match { case 0 => 3; case 1 => 2; case w741 => 2 }); case 1 => 1 }), (h1model(3) match { case 0 => (3 match { case 0 => 7; case 1 => 2; case w799 => (-1) }); case 1 => 2; case w509 => y }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (A * 3)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[Y]
  type F2[X <: Int, Y <: Int] = 3
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, (F2[(-2), 3] match { case 0 => (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w741] => 2 }); case 1 => 1 }), (Tuple1[H1[3]] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w799] => (-1) }); case Tuple1[1] => 2; case Tuple1[w509] => Y })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Stuck[3]] match { case Tuple1[x_2] => (Tuple1[(Tuple1[H1[3]] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w509_1] => Y })] match { case Tuple1[y_3] => H1[y_3] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
