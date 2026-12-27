package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2280:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = ((f0(7, (-1)) != (1 match { case 0 => 3; case 1 => 2; case w59 => 3 })) match { case true => y; case false => y })
  def f2(x: Int, y: Int): Int = (y match { case 0 => f0(f1(7, 0), 1); case 1 => f0(((-2) * 2), ((-1) match { case 0 => 0; case 1 => 7; case w571 => 2 })); case w195 => { val v40: Int = (0 * (-2)); (true match { case true => (-1); case false => 0 }) } })
  def f3(x: Int, y: Int): Int = ((y < ((-2) match { case 0 => 7; case 1 => (-2) })) match { case true => (x match { case 0 => (true match { case true => 3; case false => 0 }); case 1 => (1 match { case 0 => 0; case 1 => 0; case w301 => 0 }); case w115 => ((-2) + 3) }); case false => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[X <: Int, Y <: Int] <: Int = (F0[7, (-1)] != (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w59] => 3 })) match { case true => Y; case false => Y }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => F0[F1[7, 0], 1]; case Tuple1[1] => F0[((-2) * 2), (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w571] => 2 })]; case Tuple1[w195] => (Tuple1[(0 * (-2))] match { case Tuple1[v40] => ((v40 == v40) match { case true => (true match { case true => (-1); case false => 0 }) }) }) }
  type F3[X <: Int, Y <: Int] <: Int = (Y < ((-2) match { case 0 => 7; case 1 => (-2) })) match { case true => (Tuple1[X] match { case Tuple1[0] => (true match { case true => 3; case false => 0 }); case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w301] => 0 }); case Tuple1[w115] => ((-2) + 3) }); case false => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y < Stuck[(-2)]) match { case true => 1; case false => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
