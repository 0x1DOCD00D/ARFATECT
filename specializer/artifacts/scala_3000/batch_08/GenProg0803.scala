package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0803:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((!(1 <= (-2))) match { case true => ((3 / (-1)) / (3 % 7)); case false => (0 match { case 0 => f1(0, 0); case 1 => { val v394: Int = 7; 1 } }) })
  def f3(x: Int, y: Int): Int = { val v567: Int = f1((-2), ((-1) % 0)); f0(f0(0, 1), (true match { case true => (-1); case false => (-1) })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = ![(1 <= (-2))] match { case true => SafeDiv[SafeDiv[3, (-1)], SafeMod[3, 7]]; case false => (0 match { case 0 => F1[0, 0]; case 1 => (Tuple1[7] match { case Tuple1[v394] => ((v394 == v394) match { case true => 1 }) }) }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[F1[(-2), SafeMod[(-1), 0]]] match { case Tuple1[v567] => ((v567 == v567) match { case true => F0[F0[0, 1], (true match { case true => (-1); case false => (-1) })] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Tuple1[SafeMod[(-1), 0]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => y_1 }) })] match { case Tuple1[v567_2] => (-1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
