package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1883:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v318: Int = ((-1) - (-1)); v318 }) })
  def f1(x: Int, y: Int): Int = (y * { val v75: Int = (true match { case true => 7; case false => 0 }); ((-1) - 7) })
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = (((3 match { case 0 => 3; case 1 => (-2); case w619 => 7 }) match { case 0 => { val v790: Int = (-2); 0 }; case 1 => (1 - 3); case w971 => h1model(0) }) / x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[((-1) - (-1))] match { case Tuple1[v318] => ((v318 == v318) match { case true => v318 }) })] }
  type F1[X <: Int, Y <: Int] = (Y * (Tuple1[(true match { case true => 7; case false => 0 })] match { case Tuple1[v75] => ((-1) - 7) }))
  type F2[X <: Int, Y <: Int] = 0
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(Tuple1[(Tuple1[3] match { case Tuple1[0] => 3; case Tuple1[1] => (-2); case Tuple1[w619] => 7 })] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v790] => ((v790 == v790) match { case true => 0 }) }); case Tuple1[1] => (1 - 3); case Tuple1[w971] => H1[0] }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[H1[0], 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 3]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-1)]
