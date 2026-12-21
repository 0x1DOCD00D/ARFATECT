package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0094:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = { val v689: Int = ((!false) match { case true => (3 match { case 0 => 0; case 1 => (-1) }); case false => 0 }); ({ val v100: Int = 2; 0 } / 0) }
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = ({ val v507: Int = { val v570: Int = 7; 0 }; (false match { case true => (-2); case false => 0 }) } + ((!false) match { case true => ((-2) * 0); case false => x }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(![false] match { case true => (3 match { case 0 => 0; case 1 => (-1) }); case false => 0 })] match { case Tuple1[v689] => SafeDiv[(Tuple1[2] match { case Tuple1[v100] => ((v100 == v100) match { case true => 0 }) }), 0] }
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] = ((Tuple1[(Tuple1[7] match { case Tuple1[v570] => ((v570 == v570) match { case true => 0 }) })] match { case Tuple1[v507] => (false match { case true => (-2); case false => 0 }) }) + (![false] match { case true => ((-2) * 0); case false => X }))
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
