package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1763:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!true) match { case true => n; case false => ((-2) / 2) })) })
  def f1(x: Int, y: Int): Int = { val v540: Int = x; { val v61: Int = (true match { case true => 0; case false => 3 }); (false match { case true => (-2); case false => 0 }) } }
  def f2(x: Int, y: Int): Int = h2impl((h2impl((-2), 1) match { case 0 => f0(2, 0); case 1 => (2 + 3); case w468 => (0 % 7) }), (-2))
  def f3(x: Int, y: Int): Int = (((!false) match { case true => { val v399: Int = 1; (-2) }; case false => 3 }) * (-1))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (![true] match { case true => N; case false => SafeDiv[(-2), 2] })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v540] => (Tuple1[(true match { case true => 0; case false => 3 })] match { case Tuple1[v61] => (false match { case true => (-2); case false => 0 }) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[H2[(-2), 1]] match { case Tuple1[0] => F0[2, 0]; case Tuple1[1] => (2 + 3); case Tuple1[w468] => SafeMod[0, 7] }), (-2)]
  type F3[X <: Int, Y <: Int] = ((![false] match { case true => (Tuple1[1] match { case Tuple1[v399] => ((v399 == v399) match { case true => (-2) }) }); case false => 3 }) * (-1))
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
