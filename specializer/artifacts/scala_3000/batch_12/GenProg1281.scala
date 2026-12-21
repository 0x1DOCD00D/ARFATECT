package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1281:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false || true) match { case true => { val v937: Int = (-2); 3 }; case false => a })) })
  def f1(x: Int, y: Int): Int = { val v648: Int = x; (x match { case 0 => f0((-2), 0); case 1 => (3 * (-2)) }) }
  def f2(x: Int, y: Int): Int = ((2 * x) + { val v562: Int = h1model(0); f0(7, 0) })
  def f3(x: Int, y: Int): Int = h1model(x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((false || true) match { case true => (Tuple1[(-2)] match { case Tuple1[v937] => ((v937 == v937) match { case true => 3 }) }); case false => A })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v648] => (X match { case 0 => F0[(-2), 0]; case 1 => (3 * (-2)) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((2 * X) + (Tuple1[H1[0]] match { case Tuple1[v562] => ((v562 == v562) match { case true => F0[7, 0] }) }))
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
