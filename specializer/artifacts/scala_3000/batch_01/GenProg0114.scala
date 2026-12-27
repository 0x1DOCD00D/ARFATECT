package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0114:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) match { case 0 => (-1); case 1 => 1; case w163 => 1 }) match { case 0 => 3; case 1 => h1model(1); case w501 => n })) })
  def f1(x: Int, y: Int): Int = (x - ((false match { case true => 0; case false => (-1) }) / y))
  def f2(x: Int, y: Int): Int = (((false match { case true => 7; case false => 0 }) match { case 0 => 0; case 1 => { val v391: Int = 0; 0 }; case w321 => h2impl(0, 3) }) + h2impl(h1model((-1)), 0))
  def f3(x: Int, y: Int): Int = (((false match { case true => 0; case false => 3 }) == ((-1) / 0)) match { case true => { val v284: Int = (-1); (false match { case true => 3; case false => 3 }) }; case false => { val v576: Int = h2impl(7, 7); f2(3, 1) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(Tuple1[(-1)] match { case Tuple1[0] => (-1); case Tuple1[1] => 1; case Tuple1[w163] => 1 })] match { case Tuple1[0] => 3; case Tuple1[1] => H1[1]; case Tuple1[w501] => N })] }
  type F1[X <: Int, Y <: Int] = (X - SafeDiv[(false match { case true => 0; case false => (-1) }), Y])
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(false match { case true => 7; case false => 0 })] match { case Tuple1[0] => 0; case Tuple1[1] => (Tuple1[0] match { case Tuple1[v391] => ((v391 == v391) match { case true => 0 }) }); case Tuple1[w321] => H2[0, 3] }) + H2[H1[(-1)], 0])
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((false match { case true => 0; case false => 3 }) == SafeDiv[(-1), 0]) match { case true => (Tuple1[(-1)] match { case Tuple1[v284] => ((v284 == v284) match { case true => (false match { case true => 3; case false => 3 }) }) }); case false => (Tuple1[H2[7, 7]] match { case Tuple1[v576] => ((v576 == v576) match { case true => F2[H1, H2, 3, 1] }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (3 == SafeDiv[(-1), 0]) match { case true => 3; case false => (Tuple1[H2[7, 7]] match { case Tuple1[v576_1] => ((v576_1 == v576_1) match { case true => (0 + H2[H1[(-1)], 0]) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
