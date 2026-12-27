package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2119:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (0 - { val v67: Int = (-2); (-1) })) })
  def f1(x: Int, y: Int): Int = (((0 + 0) == (false match { case true => 0; case false => (-2) })) match { case true => { val v342: Int = (1 match { case 0 => 1; case 1 => 2; case w798 => (-2) }); v342 }; case false => ((7 - 2) / { val v958: Int = 2; (-1) }) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = (x match { case 0 => ((!false) match { case true => f1((-2), 1); case false => h1model((-2)) }); case 1 => y; case w767 => (((-2) == 3) match { case true => (0 + 3); case false => (1 % 7) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (0 - (Tuple1[(-2)] match { case Tuple1[v67] => ((v67 == v67) match { case true => (-1) }) }))] }
  type F1[X <: Int, Y <: Int] <: Int = ((0 + 0) == (false match { case true => 0; case false => (-2) })) match { case true => (Tuple1[(Tuple1[1] match { case Tuple1[0] => 1; case Tuple1[1] => 2; case Tuple1[w798] => (-2) })] match { case Tuple1[v342] => v342 }); case false => SafeDiv[(7 - 2), (Tuple1[2] match { case Tuple1[v958] => ((v958 == v958) match { case true => (-1) }) })] }
  type F2[X <: Int, Y <: Int] = X
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => (![false] match { case true => F1[(-2), 1]; case false => H1[(-2)] }); case Tuple1[1] => Y; case Tuple1[w767] => (((-2) == 3) match { case true => (0 + 3); case false => SafeMod[1, 7] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-5)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
