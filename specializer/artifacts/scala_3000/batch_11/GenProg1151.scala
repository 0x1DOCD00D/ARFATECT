package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1151:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => h1model(2); case 1 => { val v663: Int = (-2); (-1) }; case w388 => (2 match { case 0 => 1; case 1 => (-1); case w964 => 1 }) })) })
  def f1(x: Int, y: Int): Int = (true match { case true => 3; case false => ({ val v514: Int = 7; 7 } / (3 % 2)) })
  def f2(x: Int, y: Int): Int = (x / y)
  def f3(x: Int, y: Int): Int = h1model(0)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[A] match { case Tuple1[0] => H1[2]; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[v663] => ((v663 == v663) match { case true => (-1) }) }); case Tuple1[w388] => (Tuple1[2] match { case Tuple1[0] => 1; case Tuple1[1] => (-1); case Tuple1[w964] => 1 }) })] }
  type F1[X <: Int, Y <: Int] <: Int = true match { case true => 3; case false => SafeDiv[(Tuple1[7] match { case Tuple1[v514] => ((v514 == v514) match { case true => 7 }) }), SafeMod[3, 2]] }
  type F2[X <: Int, Y <: Int] = SafeDiv[X, Y]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[0]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
