package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0361:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((0 match { case 0 => 1; case 1 => 7 }))) })
  def f1(x: Int, y: Int): Int = (((0 match { case 0 => 2; case 1 => 7; case w848 => 1 }) == ((-1) + 1)) match { case true => f0({ val v163: Int = 0; (-1) }, f0(0, 0)); case false => f0((0 match { case 0 => 0; case 1 => 2 }), x) })
  def f2(x: Int, y: Int): Int = (7 * (h2impl(7, 1) % y))
  def f3(x: Int, y: Int): Int = (((3 != 0) || (!true)) match { case true => (true match { case true => (false match { case true => 2; case false => (-1) }); case false => x }); case false => y })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(0 match { case 0 => 1; case 1 => 7 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w848] => 1 }) == ((-1) + 1)) match { case true => F0[H1, (Tuple1[0] match { case Tuple1[v163] => ((v163 == v163) match { case true => (-1) }) }), F0[H1, 0, 0]]; case false => F0[H1, (0 match { case 0 => 0; case 1 => 2 }), X] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (7 * SafeMod[H2[7, 1], Y])
  type F3[X <: Int, Y <: Int] <: Int = ((3 != 0) || ![true]) match { case true => (true match { case true => (false match { case true => 2; case false => (-1) }); case false => X }); case false => Y }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
