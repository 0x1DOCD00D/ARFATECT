package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2557:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-2) + (3 match { case 0 => 2; case 1 => 0; case w518 => 2 }))) })
  def f1(x: Int, y: Int): Int = ((y <= (0 - 2)) match { case true => ((3 / 1) match { case 0 => h1model(0); case 1 => { val v406: Int = 0; 0 }; case w792 => h2impl(3, 3) }); case false => ((false || true) match { case true => 3; case false => (3 / 1) }) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((-2) + (Tuple1[3] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w518] => 2 }))] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y <= (0 - 2)) match { case true => (Tuple1[SafeDiv[3, 1]] match { case Tuple1[0] => H1[0]; case Tuple1[1] => (Tuple1[0] match { case Tuple1[v406] => ((v406 == v406) match { case true => 0 }) }); case Tuple1[w792] => H2[3, 3] }); case false => ((false || true) match { case true => 3; case false => SafeDiv[3, 1] }) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = Y
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
