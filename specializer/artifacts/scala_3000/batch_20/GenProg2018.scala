package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2018:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 <= 2) match { case true => (2 * 1); case false => 0 })) })
  def f1(x: Int, y: Int): Int = f0(x, ((2 match { case 0 => 3; case 1 => 0; case w810 => 0 }) % y))
  def f2(x: Int, y: Int): Int = 1
  def f3(x: Int, y: Int): Int = (h2impl(x, { val v813: Int = 1; (-1) }) + (x match { case 0 => 7; case 1 => { val v452: Int = 2; (-1) } }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((3 <= 2) match { case true => (2 * 1); case false => 0 })] }
  type F1[X <: Int, Y <: Int] = F0[X, SafeMod[(Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w810] => 0 }), Y]]
  type F2[X <: Int, Y <: Int] = 1
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[X, (Tuple1[1] match { case Tuple1[v813] => ((v813 == v813) match { case true => (-1) }) })] + (X match { case 0 => 7; case 1 => (Tuple1[2] match { case Tuple1[v452] => ((v452 == v452) match { case true => (-1) }) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H2[2, (-1)] + Stuck[2])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 8]
