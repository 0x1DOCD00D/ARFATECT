package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1059:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (2 match { case 0 => ((-1) match { case 0 => 2; case 1 => 1; case w297 => 7 }); case 1 => ((-2) % 1); case w660 => 1 })) })
  def f1(x: Int, y: Int): Int = ((((-1) == 1) || (true && true)) match { case true => 0; case false => ((false match { case true => 2; case false => 7 }) / x) })
  def f2(x: Int, y: Int): Int = (x match { case 0 => y; case 1 => x })
  def f3(x: Int, y: Int): Int = { val v718: Int = { val v138: Int = ((-1) - 7); (7 * 3) }; ((false match { case true => 1; case false => 0 }) + (true match { case true => (-2); case false => 7 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[2] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w297] => 7 }); case Tuple1[1] => SafeMod[(-2), 1]; case Tuple1[w660] => 1 })] }
  type F1[X <: Int, Y <: Int] <: Int = (((-1) == 1) || (true && true)) match { case true => 0; case false => SafeDiv[(false match { case true => 2; case false => 7 }), X] }
  type F2[X <: Int, Y <: Int] <: Int = X match { case 0 => Y; case 1 => X }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[((-1) - 7)] match { case Tuple1[v138] => ((v138 == v138) match { case true => (7 * 3) }) })] match { case Tuple1[v718] => ((false match { case true => 1; case false => 0 }) + (true match { case true => (-2); case false => 7 })) }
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
