package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1777:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(3) % (-1))) })
  def f1(x: Int, y: Int): Int = ((x match { case 0 => y; case 1 => 1; case w550 => (0 % (-1)) }) match { case 0 => y; case 1 => (x match { case 0 => (-1); case 1 => ((-1) - 2); case w15 => { val v757: Int = 0; 7 } }); case w991 => w991 })
  def f2(x: Int, y: Int): Int = h2impl(h2impl((true match { case true => 2; case false => 2 }), (-2)), x)
  def f3(x: Int, y: Int): Int = 3

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), SafeMod[H1[3], (-1)]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[X] match { case Tuple1[0] => Y; case Tuple1[1] => 1; case Tuple1[w550] => SafeMod[0, (-1)] })] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[X] match { case Tuple1[0] => (-1); case Tuple1[1] => ((-1) - 2); case Tuple1[w15] => (Tuple1[0] match { case Tuple1[v757] => ((v757 == v757) match { case true => 7 }) }) }); case Tuple1[w991] => w991 }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H2[(true match { case true => 2; case false => 2 }), (-2)], X]
  type F3[X <: Int, Y <: Int] = 3
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
