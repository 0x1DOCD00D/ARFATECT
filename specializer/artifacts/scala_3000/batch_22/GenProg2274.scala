package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2274:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl(7, (-2)) % (-1))) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = ({ val v967: Int = (false match { case true => 1; case false => 2 }); y } match { case 0 => x; case 1 => (x * y); case w205 => ((1 <= 1) match { case true => { val v668: Int = 1; 1 }; case false => ((-1) - 3) }) })
  def f3(x: Int, y: Int): Int = h1model(((3 / 1) - h2impl((-2), 7)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), SafeMod[H2[7, (-2)], (-1)]] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(false match { case true => 1; case false => 2 })] match { case Tuple1[v967] => Y })] match { case Tuple1[0] => X; case Tuple1[1] => (X * Y); case Tuple1[w205] => ((1 <= 1) match { case true => (Tuple1[1] match { case Tuple1[v668] => ((v668 == v668) match { case true => 1 }) }); case false => ((-1) - 3) }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(SafeDiv[3, 1] - H2[(-2), 7])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H1[(3 - H2[(-2), 7])]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
