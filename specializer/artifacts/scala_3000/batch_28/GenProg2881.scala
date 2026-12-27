package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2881:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 / 2) - { val v214: Int = 0; 3 })) })
  def f1(x: Int, y: Int): Int = (x + ({ val v687: Int = (-2); 0 } * f0((-2), 0)))
  def f2(x: Int, y: Int): Int = ((x <= (true match { case true => 7; case false => (-1) })) match { case true => { val v681: Int = { val v678: Int = 0; 3 }; v681 }; case false => ((0 <= (-2)) match { case true => (true match { case true => 1; case false => 1 }); case false => y }) })
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeDiv[7, 2] - (Tuple1[0] match { case Tuple1[v214] => ((v214 == v214) match { case true => 3 }) }))] }
  type F1[X <: Int, Y <: Int] = (X + ((Tuple1[(-2)] match { case Tuple1[v687] => ((v687 == v687) match { case true => 0 }) }) * F0[(-2), 0]))
  type F2[X <: Int, Y <: Int] <: Int = (X <= (true match { case true => 7; case false => (-1) })) match { case true => (Tuple1[(Tuple1[0] match { case Tuple1[v678] => ((v678 == v678) match { case true => 3 }) })] match { case Tuple1[v681] => v681 }); case false => ((0 <= (-2)) match { case true => (true match { case true => 1; case false => 1 }); case false => Y }) }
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
