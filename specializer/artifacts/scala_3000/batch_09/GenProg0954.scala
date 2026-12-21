package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0954:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 == 0) match { case true => n; case false => a })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = (((0 match { case 0 => 0; case 1 => 7; case w545 => 0 }) != f0(0, 2)) match { case true => y; case false => y })
  def f3(x: Int, y: Int): Int = f2(f2({ val v697: Int = 1; 3 }, y), h1model(h2impl(7, (-2))))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((7 == 0) match { case true => N; case false => A })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = ((Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w545] => 0 }) != F0[0, 2]) match { case true => Y; case false => Y }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[F2[(Tuple1[1] match { case Tuple1[v697] => ((v697 == v697) match { case true => 3 }) }), Y], H1[H2[7, (-2)]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[H2[7, (-2)]]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => y_1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
