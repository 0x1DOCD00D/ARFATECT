package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0157:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 match { case 0 => 2; case 1 => 2; case w334 => 1 }) * 0)) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (0 match { case 0 => y; case 1 => f0(x, (false match { case true => 0; case false => 1 })); case w482 => ({ val v728: Int = 0; 2 } * (false match { case true => 1; case false => 1 })) })
  def f3(x: Int, y: Int): Int = (2 match { case 0 => h2impl(h2impl(3, (-1)), y); case 1 => (-1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w334] => 1 }) * 0)] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => Y; case Tuple1[1] => F0[X, (false match { case true => 0; case false => 1 })]; case Tuple1[w482] => ((Tuple1[0] match { case Tuple1[v728] => ((v728 == v728) match { case true => 2 }) }) * (false match { case true => 1; case false => 1 })) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = 2 match { case 0 => H2[H2[3, (-1)], Y]; case 1 => (-1) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Stuck[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
