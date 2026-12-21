package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0251:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 match { case 0 => 7; case 1 => 1; case w982 => (-1) }) match { case 0 => (1 match { case 0 => 2; case 1 => (-1); case w545 => 2 }); case 1 => (0 match { case 0 => 0; case 1 => (-1); case w899 => 0 }) })) })
  def f1(x: Int, y: Int): Int = h1model(x)
  def f2(x: Int, y: Int): Int = f1((x - { val v130: Int = (-1); 2 }), { val v547: Int = 0; ((-2) / (-2)) })
  def f3(x: Int, y: Int): Int = (-2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w982] => (-1) }) match { case 0 => (Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => (-1); case Tuple1[w545] => 2 }); case 1 => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w899] => 0 }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, (X - (Tuple1[(-1)] match { case Tuple1[v130] => ((v130 == v130) match { case true => 2 }) })), (Tuple1[0] match { case Tuple1[v547] => ((v547 == v547) match { case true => SafeDiv[(-2), (-2)] }) })]
  type F3[X <: Int, Y <: Int] = (-2)
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
