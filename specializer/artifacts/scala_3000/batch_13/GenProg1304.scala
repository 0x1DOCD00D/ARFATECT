package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1304:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0((3 match { case 0 => { val v872: Int = 2; 2 }; case 1 => (false match { case true => (-1); case false => 2 }); case w176 => (false match { case true => (-1); case false => 3 }) }), ((2 <= 3) match { case true => (-2); case false => (7 - 7) }))
  def f2(x: Int, y: Int): Int = ((x * 0) / x)
  def f3(x: Int, y: Int): Int = ((x match { case 0 => y; case 1 => (false match { case true => 1; case false => (-2) }); case w361 => f0(0, (-1)) }) + (h1model((-2)) match { case 0 => 0; case 1 => 1 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = F0[(Tuple1[3] match { case Tuple1[0] => (Tuple1[2] match { case Tuple1[v872] => ((v872 == v872) match { case true => 2 }) }); case Tuple1[1] => (false match { case true => (-1); case false => 2 }); case Tuple1[w176] => (false match { case true => (-1); case false => 3 }) }), ((2 <= 3) match { case true => (-2); case false => (7 - 7) })]
  type F2[X <: Int, Y <: Int] = SafeDiv[(X * 0), X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[X] match { case Tuple1[0] => Y; case Tuple1[1] => (false match { case true => 1; case false => (-2) }); case Tuple1[w361] => F0[0, (-1)] }) + (H1[(-2)] match { case 0 => 0; case 1 => 1 }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((-1) + (H1[(-2)] match { case 0 => 0; case 1 => 1 }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
