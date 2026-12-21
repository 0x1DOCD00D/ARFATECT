package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0133:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 < 7) match { case true => (7 + 0); case false => { val v196: Int = (-1); 0 } })) })
  def f1(x: Int, y: Int): Int = f0(1, (((-2) match { case 0 => 1; case 1 => 0 }) + y))
  def f2(x: Int, y: Int): Int = h1model(x)
  def f3(x: Int, y: Int): Int = f2((-1), h1model(2))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((7 < 7) match { case true => (7 + 0); case false => (Tuple1[(-1)] match { case Tuple1[v196] => ((v196 == v196) match { case true => 0 }) }) })] }
  type F1[X <: Int, Y <: Int] = F0[1, (((-2) match { case 0 => 1; case 1 => 0 }) + Y)]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F2[H1, (-1), H1[2]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[2]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => H1[(-1)] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
