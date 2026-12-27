package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2134:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-2) match { case 0 => h1model(1); case 1 => ((-2) - (-1)); case w492 => ((-2) - 1) })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = { val v294: Int = ((0 / 0) match { case 0 => (2 % (-1)); case 1 => ((-1) match { case 0 => 0; case 1 => 0; case w815 => 0 }) }); ((3 match { case 0 => 0; case 1 => 0; case w669 => 0 }) % { val v929: Int = 0; 7 }) }
  def f3(x: Int, y: Int): Int = ((f0(1, 7) * (1 % (-2))) * 2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[(-2)] match { case Tuple1[0] => H1[1]; case Tuple1[1] => ((-2) - (-1)); case Tuple1[w492] => ((-2) - 1) })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(SafeDiv[0, 0] match { case 0 => SafeMod[2, (-1)]; case 1 => (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w815] => 0 }) })] match { case Tuple1[v294] => SafeMod[(Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w669] => 0 }), (Tuple1[0] match { case Tuple1[v929] => ((v929 == v929) match { case true => 7 }) })] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((F0[H1, 1, 7] * SafeMod[1, (-2)]) * 2)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-6)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-6)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-6)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-6)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-6)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-6)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-6)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-6)]
