package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1108:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = f0((-1), ((3 % (-1)) + (true match { case true => (-1); case false => 0 })))
  def f2(x: Int, y: Int): Int = ((((-1) - 0) + x) match { case 0 => ((true match { case true => 0; case false => (-1) }) match { case 0 => (-2); case 1 => (3 / 2) }); case 1 => (1 - { val v137: Int = (-1); 1 }); case w391 => (x * f0((-1), 1)) })
  def f3(x: Int, y: Int): Int = f2(y, (x match { case 0 => 1; case 1 => h1model(1) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = F0[(-1), (SafeMod[3, (-1)] + (true match { case true => (-1); case false => 0 }))]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(((-1) - 0) + X)] match { case Tuple1[0] => ((true match { case true => 0; case false => (-1) }) match { case 0 => (-2); case 1 => SafeDiv[3, 2] }); case Tuple1[1] => (1 - (Tuple1[(-1)] match { case Tuple1[v137] => ((v137 == v137) match { case true => 1 }) })); case Tuple1[w391] => (X * F0[(-1), 1]) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F2[Y, (X match { case 0 => 1; case 1 => H1[1] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Stuck[2]] match { case Tuple1[y_1] => (Tuple1[((-1) + Y)] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w391_2] => (Y * 1) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
