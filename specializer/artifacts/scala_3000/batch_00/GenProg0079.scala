package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0079:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((7 match { case 0 => 7; case 1 => (-2) }))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = h2impl(f1(0, 0), { val v320: Int = (3 * 1); v320 })
  def f3(x: Int, y: Int): Int = ({ val v388: Int = (1 / (-1)); { val v699: Int = 0; 1 } } match { case 0 => ({ val v825: Int = (-2); 0 } + f2((-1), (-1))); case 1 => ((2 < (-2)) match { case true => (7 / (-1)); case false => x }); case w396 => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(7 match { case 0 => 7; case 1 => (-2) })]] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F1[0, 0], (Tuple1[(3 * 1)] match { case Tuple1[v320] => ((v320 == v320) match { case true => v320 }) })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[SafeDiv[1, (-1)]] match { case Tuple1[v388] => ((v388 == v388) match { case true => (Tuple1[0] match { case Tuple1[v699] => ((v699 == v699) match { case true => 1 }) }) }) })] match { case Tuple1[0] => ((Tuple1[(-2)] match { case Tuple1[v825] => ((v825 == v825) match { case true => 0 }) }) + F2[H2, (-1), (-1)]); case Tuple1[1] => ((2 < (-2)) match { case true => SafeDiv[7, (-1)]; case false => X }); case Tuple1[w396] => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
