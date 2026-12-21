package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2776:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 / (-2)) + h1model(0))) })
  def f1(x: Int, y: Int): Int = (((2 - 7) == (false match { case true => 2; case false => (-1) })) match { case true => x; case false => h2impl((1 % 1), (false match { case true => 3; case false => (-2) })) })
  def f2(x: Int, y: Int): Int = ((true && (7 == 0)) match { case true => f1({ val v438: Int = (-1); (-2) }, f1(3, (-2))); case false => ((-2) % ((-1) * 3)) })
  def f3(x: Int, y: Int): Int = (((!false) match { case true => h1model(3); case false => x }) / 1)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (SafeDiv[2, (-2)] + H1[0])] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((2 - 7) == (false match { case true => 2; case false => (-1) })) match { case true => X; case false => H2[SafeMod[1, 1], (false match { case true => 3; case false => (-2) })] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (true && (7 == 0)) match { case true => F1[H2, (Tuple1[(-1)] match { case Tuple1[v438] => ((v438 == v438) match { case true => (-2) }) }), F1[H2, 3, (-2)]]; case false => SafeMod[(-2), ((-1) * 3)] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(![false] match { case true => H1[3]; case false => X }), 1]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[H1[3], 1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 6]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 6]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 6]
