package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1704:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(a, 0)) })
  def f1(x: Int, y: Int): Int = (h2impl((false match { case true => (-2); case false => 1 }), (7 % (-1))) - ((3 % 7) + (true match { case true => 1; case false => (-2) })))
  def f2(x: Int, y: Int): Int = 7
  def f3(x: Int, y: Int): Int = { val v390: Int = { val v972: Int = (0 match { case 0 => 7; case 1 => 1 }); x }; f1((0 match { case 0 => 3; case 1 => 3; case w643 => 7 }), f2(1, 7)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[A, 0]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[(false match { case true => (-2); case false => 1 }), SafeMod[7, (-1)]] - (SafeMod[3, 7] + (true match { case true => 1; case false => (-2) })))
  type F2[X <: Int, Y <: Int] = 7
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(0 match { case 0 => 7; case 1 => 1 })] match { case Tuple1[v972] => X })] match { case Tuple1[v390] => F1[H2, (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 3; case Tuple1[w643] => 7 }), F2[1, 7]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H2[1, 0] - 4)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
