package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1224:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = { val v351: Int = ((0 == 1) match { case true => { val v110: Int = 0; 0 }; case false => (true match { case true => (-2); case false => 2 }) }); h2impl((1 match { case 0 => (-2); case 1 => (-2); case w79 => 0 }), h2impl(1, 7)) }
  def f3(x: Int, y: Int): Int = (y - ((true match { case true => 7; case false => 2 }) + x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 == 1) match { case true => (Tuple1[0] match { case Tuple1[v110] => ((v110 == v110) match { case true => 0 }) }); case false => (true match { case true => (-2); case false => 2 }) })] match { case Tuple1[v351] => H2[(Tuple1[1] match { case Tuple1[0] => (-2); case Tuple1[1] => (-2); case Tuple1[w79] => 0 }), H2[1, 7]] }
  type F3[X <: Int, Y <: Int] = (Y - ((true match { case true => 7; case false => 2 }) + X))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (Y - 9)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-5)]
  val closedCheck1 = summon[F3[0, 1] =:= (-6)]
  val closedCheck2 = summon[F3[2, 1] =:= (-8)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-11)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-9)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-8)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-5)]
