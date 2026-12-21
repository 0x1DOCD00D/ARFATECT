package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0127:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = { val v494: Int = ({ val v612: Int = 0; 0 } + (false match { case true => 0; case false => 1 })); (h1model(7) match { case 0 => ((-1) / 2); case 1 => f0(3, 7); case w838 => f0(3, 2) }) }
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = ((0 * 2) match { case 0 => h2impl(h2impl(0, 2), (true match { case true => 7; case false => 7 })); case 1 => x; case w217 => w217 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[0] match { case Tuple1[v612] => ((v612 == v612) match { case true => 0 }) }) + (false match { case true => 0; case false => 1 }))] match { case Tuple1[v494] => ((v494 == v494) match { case true => (Tuple1[H1[7]] match { case Tuple1[0] => SafeDiv[(-1), 2]; case Tuple1[1] => F0[3, 7]; case Tuple1[w838] => F0[3, 2] }) }) }
  type F2[X <: Int, Y <: Int] = X
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(0 * 2)] match { case Tuple1[0] => H2[H2[0, 2], (true match { case true => 7; case false => 7 })]; case Tuple1[1] => X; case Tuple1[w217] => w217 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H2[0, 2], 7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-13)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-13)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-13)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-13)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-13)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-13)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-13)]
