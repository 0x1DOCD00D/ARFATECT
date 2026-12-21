package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2793:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = (true match { case true => h2impl((7 match { case 0 => 0; case 1 => 7; case w600 => 1 }), y); case false => (((-1) == 2) match { case true => (2 match { case 0 => 2; case 1 => 2 }); case false => f0(0, 0) }) })
  def f2(x: Int, y: Int): Int = ((x match { case 0 => (false match { case true => 1; case false => 7 }); case 1 => 2; case w260 => w260 }) - (-1))
  def f3(x: Int, y: Int): Int = ((7 / (2 + (-2))) match { case 0 => (y match { case 0 => y; case 1 => y; case w359 => w359 }); case 1 => (((-2) < 3) match { case true => { val v835: Int = 7; 0 }; case false => (true match { case true => (-1); case false => (-2) }) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = true match { case true => H2[(Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w600] => 1 }), Y]; case false => (((-1) == 2) match { case true => (2 match { case 0 => 2; case 1 => 2 }); case false => F0[H1, 0, 0] }) }
  type F2[X <: Int, Y <: Int] = ((Tuple1[X] match { case Tuple1[0] => (false match { case true => 1; case false => 7 }); case Tuple1[1] => 2; case Tuple1[w260] => w260 }) - (-1))
  type F3[X <: Int, Y <: Int] <: Int = SafeDiv[7, (2 + (-2))] match { case 0 => (Tuple1[Y] match { case Tuple1[0] => Y; case Tuple1[1] => Y; case Tuple1[w359] => w359 }); case 1 => (((-2) < 3) match { case true => (Tuple1[7] match { case Tuple1[v835] => ((v835 == v835) match { case true => 0 }) }); case false => (true match { case true => (-1); case false => (-2) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = SafeDiv[7, 0] match { case 0 => (Tuple1[Y] match { case Tuple1[0] => Y; case Tuple1[1] => Y; case Tuple1[w359_1] => w359_1 }); case 1 => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
