package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0336:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 match { case 0 => 0; case 1 => 1; case w971 => 3 }) match { case 0 => a; case 1 => h1model((-2)); case w322 => 0 })) })
  def f1(x: Int, y: Int): Int = { val v625: Int = (y % (-1)); v625 }
  def f2(x: Int, y: Int): Int = { val v870: Int = { val v184: Int = (7 + 1); f1(0, 7) }; y }
  def f3(x: Int, y: Int): Int = (f0(y, (3 match { case 0 => 1; case 1 => (-1) })) match { case 0 => y; case 1 => x; case w85 => { val v16: Int = (true match { case true => 0; case false => 2 }); 1 } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w971] => 3 })] match { case Tuple1[0] => A; case Tuple1[1] => H1[(-2)]; case Tuple1[w322] => 0 })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[Y, (-1)]] match { case Tuple1[v625] => ((v625 == v625) match { case true => v625 }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(7 + 1)] match { case Tuple1[v184] => ((v184 == v184) match { case true => F1[0, 7] }) })] match { case Tuple1[v870] => Y }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1, Y, (3 match { case 0 => 1; case 1 => (-1) })]] match { case Tuple1[0] => Y; case Tuple1[1] => X; case Tuple1[w85] => (Tuple1[(true match { case true => 0; case false => 2 })] match { case Tuple1[v16] => 1 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Stuck[3]] match { case Tuple1[a_1] => ((Y <= 0) match { case true => a_1; case false => Resf0_0[H1, (Y - 1), H1[(-2)]] }) })] match { case Tuple1[0] => Y; case Tuple1[1] => 2; case Tuple1[w85_2] => 1 }
  type Resf0_0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, (N - 1), H1[(-2)]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
