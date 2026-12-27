package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1475:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v64: Int = (3 + 2); h1model(1) }) })
  def f1(x: Int, y: Int): Int = ((0 == (1 match { case 0 => 0; case 1 => (-1) })) match { case true => { val v122: Int = { val v787: Int = (-2); 0 }; (0 % 1) }; case false => (((-2) < 0) match { case true => 1; case false => f0(0, 2) }) })
  def f2(x: Int, y: Int): Int = { val v453: Int = f1(1, (-1)); 2 }
  def f3(x: Int, y: Int): Int = ((h2impl(3, 2) match { case 0 => { val v140: Int = 0; 2 }; case 1 => { val v310: Int = 7; 0 }; case w992 => h1model(7) }) match { case 0 => h2impl(y, f2(0, 7)); case 1 => ((7 % 0) * (0 % 2)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(3 + 2)] match { case Tuple1[v64] => ((v64 == v64) match { case true => H1[1] }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (0 == (1 match { case 0 => 0; case 1 => (-1) })) match { case true => (Tuple1[(Tuple1[(-2)] match { case Tuple1[v787] => ((v787 == v787) match { case true => 0 }) })] match { case Tuple1[v122] => SafeMod[0, 1] }); case false => (((-2) < 0) match { case true => 1; case false => F0[H1, 0, 2] }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[H1, 1, (-1)]] match { case Tuple1[v453] => ((v453 == v453) match { case true => 2 }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Tuple1[H2[3, 2]] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[v140] => ((v140 == v140) match { case true => 2 }) }); case Tuple1[1] => (Tuple1[7] match { case Tuple1[v310] => ((v310 == v310) match { case true => 0 }) }); case Tuple1[w992] => H1[7] }) match { case 0 => H2[Y, F2[H1, 0, 7]]; case 1 => (SafeMod[7, 0] * SafeMod[0, 2]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (Tuple1[H2[3, 2]] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w992_1] => H1[7] }) match { case 0 => H2[Y, 2]; case 1 => (SafeMod[7, 0] * 0) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
