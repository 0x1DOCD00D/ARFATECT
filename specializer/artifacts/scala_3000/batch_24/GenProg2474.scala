package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2474:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true match { case true => 0; case false => (-2) }) * a)) })
  def f1(x: Int, y: Int): Int = (y + y)
  def f2(x: Int, y: Int): Int = (y % ({ val v38: Int = (-2); 7 } match { case 0 => (7 - (-2)); case 1 => 0 }))
  def f3(x: Int, y: Int): Int = f2(h2impl(f1(0, (-2)), (3 + (-2))), 7)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((true match { case true => 0; case false => (-2) }) * A)] }
  type F1[X <: Int, Y <: Int] = (Y + Y)
  type F2[X <: Int, Y <: Int] = SafeMod[Y, ((Tuple1[(-2)] match { case Tuple1[v38] => ((v38 == v38) match { case true => 7 }) }) match { case 0 => (7 - (-2)); case 1 => 0 })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H2[F1[0, (-2)], (3 + (-2))], 7]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[(-4), 1]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => SafeMod[7, Stuck[7]] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
