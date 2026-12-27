package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2961:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(2)) })
  def f1(x: Int, y: Int): Int = ((x / (3 match { case 0 => 2; case 1 => 3 })) - { val v434: Int = x; ((-1) + 3) })
  def f2(x: Int, y: Int): Int = (((3 match { case 0 => 7; case 1 => 3; case w503 => 2 }) == h2impl(2, (-1))) match { case true => (h1model(2) % f1(1, 1)); case false => (h2impl(0, 1) % x) })
  def f3(x: Int, y: Int): Int = ((!(3 < 1)) match { case true => (y % (0 match { case 0 => 0; case 1 => 2; case w903 => 1 })); case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[2]] }
  type F1[X <: Int, Y <: Int] = (SafeDiv[X, (3 match { case 0 => 2; case 1 => 3 })] - (Tuple1[X] match { case Tuple1[v434] => ((-1) + 3) }))
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => 3; case Tuple1[w503] => 2 }) == H2[2, (-1)]) match { case true => SafeMod[H1[2], F1[1, 1]]; case false => SafeMod[H2[0, 1], X] }
  type F3[X <: Int, Y <: Int] <: Int = ![(3 < 1)] match { case true => SafeMod[Y, (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w903] => 1 })]; case false => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = SafeMod[Y, 0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
