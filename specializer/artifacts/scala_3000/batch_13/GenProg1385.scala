package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1385:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (2 - a)) })
  def f1(x: Int, y: Int): Int = ((!(!true)) match { case true => ((1 < 3) match { case true => h1model((-1)); case false => h1model(1) }); case false => (((-1) - 1) match { case 0 => h1model((-1)); case 1 => (true match { case true => 2; case false => 3 }); case w319 => h1model((-2)) }) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((true match { case true => 7; case false => 2 }) < (1 / (-1))) match { case true => 7; case false => ({ val v25: Int = 0; 0 } / 1) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (2 - A)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![![true]] match { case true => ((1 < 3) match { case true => H1[(-1)]; case false => H1[1] }); case false => (Tuple1[((-1) - 1)] match { case Tuple1[0] => H1[(-1)]; case Tuple1[1] => (true match { case true => 2; case false => 3 }); case Tuple1[w319] => H1[(-2)] }) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = ((true match { case true => 7; case false => 2 }) < SafeDiv[1, (-1)]) match { case true => 7; case false => SafeDiv[(Tuple1[0] match { case Tuple1[v25] => ((v25 == v25) match { case true => 0 }) }), 1] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
