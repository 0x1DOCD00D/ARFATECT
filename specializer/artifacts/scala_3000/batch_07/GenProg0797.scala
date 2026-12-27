package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0797:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v162: Int = { val v802: Int = 7; (-2) }; (true match { case true => 0; case false => 7 }) }) })
  def f1(x: Int, y: Int): Int = ((h1model(3) % (0 / 1)) - ((7 * 7) match { case 0 => (-1); case 1 => 0; case w136 => x }))
  def f2(x: Int, y: Int): Int = f0(x, ({ val v118: Int = 0; 0 } match { case 0 => h1model(1); case 1 => (-1); case w24 => (-1) }))
  def f3(x: Int, y: Int): Int = h1model(2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[7] match { case Tuple1[v802] => ((v802 == v802) match { case true => (-2) }) })] match { case Tuple1[v162] => (true match { case true => 0; case false => 7 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (SafeMod[H1[3], SafeDiv[0, 1]] - (Tuple1[(7 * 7)] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w136] => X }))
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[X, (Tuple1[(Tuple1[0] match { case Tuple1[v118] => ((v118 == v118) match { case true => 0 }) })] match { case Tuple1[0] => H1[1]; case Tuple1[1] => (-1); case Tuple1[w24] => (-1) })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[2]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
