package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2253:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = (false match { case true => 7; case false => y })
  def f2(x: Int, y: Int): Int = { val v204: Int = (((-2) <= 7) match { case true => { val v35: Int = 0; (-1) }; case false => (1 match { case 0 => 3; case 1 => 0; case w418 => 7 }) }); x }
  def f3(x: Int, y: Int): Int = (((7 match { case 0 => 2; case 1 => 0 }) != (false match { case true => 1; case false => 7 })) match { case true => h1model(7); case false => ((-2) + f2(0, 1)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[X <: Int, Y <: Int] <: Int = false match { case true => 7; case false => Y }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(((-2) <= 7) match { case true => (Tuple1[0] match { case Tuple1[v35] => ((v35 == v35) match { case true => (-1) }) }); case false => (Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w418] => 7 }) })] match { case Tuple1[v204] => X }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((7 match { case 0 => 2; case 1 => 0 }) != (false match { case true => 1; case false => 7 })) match { case true => H1[7]; case false => ((-2) + F2[0, 1]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (Stuck[7] != 7) match { case true => H1[7]; case false => ((-2) + 0) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
