package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0377:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (f0(y, h1model(1)) + ((false match { case true => 1; case false => 7 }) match { case 0 => (false match { case true => (-2); case false => (-1) }); case 1 => (true match { case true => (-2); case false => 3 }); case w184 => x }))
  def f2(x: Int, y: Int): Int = (7 / ({ val v146: Int = 0; 7 } % ((-1) match { case 0 => 2; case 1 => 3; case w948 => 3 })))
  def f3(x: Int, y: Int): Int = { val v674: Int = (y match { case 0 => 1; case 1 => x; case w564 => x }); ((1 < 2) match { case true => ((-1) % 2); case false => f0(0, (-2)) }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (F0[Y, H1[1]] + (Tuple1[(false match { case true => 1; case false => 7 })] match { case Tuple1[0] => (false match { case true => (-2); case false => (-1) }); case Tuple1[1] => (true match { case true => (-2); case false => 3 }); case Tuple1[w184] => X }))
  type F2[X <: Int, Y <: Int] = SafeDiv[7, SafeMod[(Tuple1[0] match { case Tuple1[v146] => ((v146 == v146) match { case true => 7 }) }), (Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => 3; case Tuple1[w948] => 3 })]]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[0] => 1; case Tuple1[1] => X; case Tuple1[w564] => X })] match { case Tuple1[v674] => ((1 < 2) match { case true => SafeMod[(-1), 2]; case false => F0[0, (-2)] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[0] => 1; case Tuple1[1] => 2; case Tuple1[w564_1] => 2 })] match { case Tuple1[v674_2] => (-1) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
