package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2412:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = ({ val v702: Int = (true match { case true => (-2); case false => (-2) }); x } match { case 0 => { val v12: Int = (3 / (-1)); { val v63: Int = 0; 1 } }; case 1 => ((0 < 2) match { case true => (0 match { case 0 => 2; case 1 => 1 }); case false => x }); case w807 => ((0 != 2) match { case true => y; case false => x }) })
  def f2(x: Int, y: Int): Int = 1
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(true match { case true => (-2); case false => (-2) })] match { case Tuple1[v702] => X })] match { case Tuple1[0] => (Tuple1[SafeDiv[3, (-1)]] match { case Tuple1[v12] => ((v12 == v12) match { case true => (Tuple1[0] match { case Tuple1[v63] => ((v63 == v63) match { case true => 1 }) }) }) }); case Tuple1[1] => ((0 < 2) match { case true => (0 match { case 0 => 2; case 1 => 1 }); case false => X }); case Tuple1[w807] => ((0 != 2) match { case true => Y; case false => X }) }
  type F2[X <: Int, Y <: Int] = 1
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
