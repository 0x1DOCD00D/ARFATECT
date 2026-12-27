package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1516:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (0 % 7)) })
  def f1(x: Int, y: Int): Int = (1 + f0(h1model(2), (2 % 7)))
  def f2(x: Int, y: Int): Int = (((2 <= 1) match { case true => { val v581: Int = 1; 0 }; case false => ((-1) - 2) }) match { case 0 => ((false match { case true => (-2); case false => 1 }) match { case 0 => y; case 1 => (false match { case true => 1; case false => (-2) }) }); case 1 => (-2) })
  def f3(x: Int, y: Int): Int = ((-2) * ((false match { case true => (-2); case false => 1 }) match { case 0 => x; case 1 => y; case w427 => h1model(3) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[0, 7]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (1 + F0[H1[2], SafeMod[2, 7]])
  type F2[X <: Int, Y <: Int] <: Int = ((2 <= 1) match { case true => (Tuple1[1] match { case Tuple1[v581] => ((v581 == v581) match { case true => 0 }) }); case false => ((-1) - 2) }) match { case 0 => ((false match { case true => (-2); case false => 1 }) match { case 0 => Y; case 1 => (false match { case true => 1; case false => (-2) }) }); case 1 => (-2) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((-2) * (Tuple1[(false match { case true => (-2); case false => 1 })] match { case Tuple1[0] => X; case Tuple1[1] => Y; case Tuple1[w427] => H1[3] }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = ((-2) * Y)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-8)]
