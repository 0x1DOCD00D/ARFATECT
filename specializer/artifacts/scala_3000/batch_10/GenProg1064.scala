package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1064:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((0 + 1))) })
  def f1(x: Int, y: Int): Int = (((0 <= 1) match { case true => h2impl(7, 3); case false => 0 }) match { case 0 => { val v937: Int = y; f0((-1), 1) }; case 1 => ((false match { case true => 7; case false => 0 }) * y); case w218 => w218 })
  def f2(x: Int, y: Int): Int = f1(h2impl(h1model(7), x), ((0 < 0) match { case true => { val v190: Int = (-1); (-1) }; case false => f1(3, 1) }))
  def f3(x: Int, y: Int): Int = { val v636: Int = (x + (7 - 3)); (x * (true match { case true => (-1); case false => 7 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(0 + 1)]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 <= 1) match { case true => H2[7, 3]; case false => 0 })] match { case Tuple1[0] => (Tuple1[Y] match { case Tuple1[v937] => F0[H1, (-1), 1] }); case Tuple1[1] => ((false match { case true => 7; case false => 0 }) * Y); case Tuple1[w218] => w218 }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, H2, H2[H1[7], X], ((0 < 0) match { case true => (Tuple1[(-1)] match { case Tuple1[v190] => ((v190 == v190) match { case true => (-1) }) }); case false => F1[H1, H2, 3, 1] })]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(X + (7 - 3))] match { case Tuple1[v636] => ((v636 == v636) match { case true => (X * (true match { case true => (-1); case false => 7 })) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
