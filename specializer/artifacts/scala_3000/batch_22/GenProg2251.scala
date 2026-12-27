package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2251:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl(0, (-2)) match { case 0 => h1model(1); case 1 => (1 match { case 0 => 7; case 1 => 2; case w208 => 3 }); case w904 => (false match { case true => 0; case false => (-2) }) })) })
  def f1(x: Int, y: Int): Int = f0(y, 3)
  def f2(x: Int, y: Int): Int = (2 match { case 0 => (y match { case 0 => (2 % 0); case 1 => (true match { case true => 0; case false => 0 }); case w173 => { val v479: Int = 3; 3 } }); case 1 => h1model(((-2) - 0)); case w983 => w983 })
  def f3(x: Int, y: Int): Int = ((((-2) < 0) match { case true => (7 % 0); case false => x }) * y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), (Tuple1[H2[0, (-2)]] match { case Tuple1[0] => H1[1]; case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w208] => 3 }); case Tuple1[w904] => (false match { case true => 0; case false => (-2) }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H2, Y, 3]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[0] => (Tuple1[Y] match { case Tuple1[0] => SafeMod[2, 0]; case Tuple1[1] => (true match { case true => 0; case false => 0 }); case Tuple1[w173] => (Tuple1[3] match { case Tuple1[v479] => ((v479 == v479) match { case true => 3 }) }) }); case Tuple1[1] => H1[((-2) - 0)]; case Tuple1[w983] => w983 }
  type F3[X <: Int, Y <: Int] = ((((-2) < 0) match { case true => SafeMod[7, 0]; case false => X }) * Y)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (SafeMod[7, 0] * Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
