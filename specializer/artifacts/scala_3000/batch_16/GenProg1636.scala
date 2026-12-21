package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1636:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-2)) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => ((!false) match { case true => x; case false => x }); case 1 => { val v310: Int = (7 match { case 0 => 1; case 1 => 0 }); y }; case w561 => (true match { case true => f0(7, 2); case false => h1model((-2)) }) })
  def f2(x: Int, y: Int): Int = h1model((y match { case 0 => y; case 1 => 3 }))
  def f3(x: Int, y: Int): Int = ((y match { case 0 => (2 match { case 0 => 7; case 1 => 1; case w615 => 1 }); case 1 => f2(0, 2); case w148 => y }) match { case 0 => 0; case 1 => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-2)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (![false] match { case true => X; case false => X }); case Tuple1[1] => (Tuple1[(7 match { case 0 => 1; case 1 => 0 })] match { case Tuple1[v310] => Y }); case Tuple1[w561] => (true match { case true => F0[7, 2]; case false => H1[(-2)] }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Y match { case 0 => Y; case 1 => 3 })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Tuple1[Y] match { case Tuple1[0] => (Tuple1[2] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w615] => 1 }); case Tuple1[1] => F2[H1, 0, 2]; case Tuple1[w148] => Y }) match { case 0 => 0; case 1 => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (Tuple1[Y] match { case Tuple1[0] => 1; case Tuple1[1] => H1[Stuck[2]]; case Tuple1[w148_1] => Y }) match { case 0 => 0; case 1 => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
