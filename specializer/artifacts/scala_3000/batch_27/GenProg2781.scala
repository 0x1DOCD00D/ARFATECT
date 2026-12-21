package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2781:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v606: Int = 0; 2 } % 7)) })
  def f1(x: Int, y: Int): Int = (0 match { case 0 => x; case 1 => ((true match { case true => 0; case false => (-1) }) % x); case w979 => f0(y, (0 / 0)) })
  def f2(x: Int, y: Int): Int = ((((-1) match { case 0 => 7; case 1 => 7; case w277 => 3 }) / y) match { case 0 => { val v637: Int = x; h2impl(1, 7) }; case 1 => x })
  def f3(x: Int, y: Int): Int = 2

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[(Tuple1[0] match { case Tuple1[v606] => ((v606 == v606) match { case true => 2 }) }), 7]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => X; case Tuple1[1] => SafeMod[(true match { case true => 0; case false => (-1) }), X]; case Tuple1[w979] => F0[Y, SafeDiv[0, 0]] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = SafeDiv[(Tuple1[(-1)] match { case Tuple1[0] => 7; case Tuple1[1] => 7; case Tuple1[w277] => 3 }), Y] match { case 0 => (Tuple1[X] match { case Tuple1[v637] => H2[1, 7] }); case 1 => X }
  type F3[X <: Int, Y <: Int] = 2
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
