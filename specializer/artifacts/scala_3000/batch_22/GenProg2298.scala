package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2298:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v34: Int = a; (true match { case true => (-1); case false => 7 }) }) })
  def f1(x: Int, y: Int): Int = ((0 % 0) + ({ val v604: Int = 0; (-1) } match { case 0 => { val v497: Int = 7; 3 }; case 1 => y; case w756 => (false match { case true => 3; case false => (-1) }) }))
  def f2(x: Int, y: Int): Int = (y / y)
  def f3(x: Int, y: Int): Int = { val v104: Int = x; 7 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[A] match { case Tuple1[v34] => (true match { case true => (-1); case false => 7 }) })] }
  type F1[X <: Int, Y <: Int] = (SafeMod[0, 0] + (Tuple1[(Tuple1[0] match { case Tuple1[v604] => ((v604 == v604) match { case true => (-1) }) })] match { case Tuple1[0] => (Tuple1[7] match { case Tuple1[v497] => ((v497 == v497) match { case true => 3 }) }); case Tuple1[1] => Y; case Tuple1[w756] => (false match { case true => 3; case false => (-1) }) }))
  type F2[X <: Int, Y <: Int] = SafeDiv[Y, Y]
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v104] => 7 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
