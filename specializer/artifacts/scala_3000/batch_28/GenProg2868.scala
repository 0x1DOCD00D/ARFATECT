package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2868:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = ({ val v207: Int = x; (0 match { case 0 => (-1); case 1 => 2; case w799 => (-2) }) } match { case 0 => h2impl(f0((-1), (-1)), { val v872: Int = 0; 2 }); case 1 => ({ val v891: Int = 7; 2 } % { val v130: Int = 0; 0 }) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ((y < y) match { case true => x; case false => ((0 % 2) - x) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Tuple1[X] match { case Tuple1[v207] => (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 2; case Tuple1[w799] => (-2) }) }) match { case 0 => H2[F0[(-1), (-1)], (Tuple1[0] match { case Tuple1[v872] => ((v872 == v872) match { case true => 2 }) })]; case 1 => SafeMod[(Tuple1[7] match { case Tuple1[v891] => ((v891 == v891) match { case true => 2 }) }), (Tuple1[0] match { case Tuple1[v130] => ((v130 == v130) match { case true => 0 }) })] }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = (Y < Y) match { case true => X; case false => (SafeMod[0, 2] - X) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y < Y) match { case true => 2; case false => (-2) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
