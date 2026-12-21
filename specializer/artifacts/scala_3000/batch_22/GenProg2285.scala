package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2285:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((3 match { case 0 => 0; case 1 => 2; case w651 => (-2) }))) })
  def f1(x: Int, y: Int): Int = (7 - (f0(2, 0) * (7 % 7)))
  def f2(x: Int, y: Int): Int = { val v687: Int = ((!false) match { case true => y; case false => h2impl(7, (-2)) }); h2impl(0, (3 % 0)) }
  def f3(x: Int, y: Int): Int = ((0 match { case 0 => (0 match { case 0 => 1; case 1 => 1; case w545 => 1 }); case 1 => (3 match { case 0 => 7; case 1 => 2; case w404 => 1 }) }) % (-1))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w651] => (-2) })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (7 - (F0[H1, 2, 0] * SafeMod[7, 7]))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(![false] match { case true => Y; case false => H2[7, (-2)] })] match { case Tuple1[v687] => H2[0, SafeMod[3, 0]] }
  type F3[X <: Int, Y <: Int] = SafeMod[(0 match { case 0 => (Tuple1[0] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w545] => 1 }); case 1 => (Tuple1[3] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w404] => 1 }) }), (-1)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
