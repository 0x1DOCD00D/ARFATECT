package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0209:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) < 1) match { case true => (-2); case false => a })) })
  def f1(x: Int, y: Int): Int = (({ val v866: Int = (-1); (-2) } == (-1)) match { case true => 7; case false => 0 })
  def f2(x: Int, y: Int): Int = ({ val v570: Int = y; { val v387: Int = 0; (-2) } } % x)
  def f3(x: Int, y: Int): Int = (y match { case 0 => f2(0, x); case 1 => ((3 / (-2)) + { val v596: Int = 3; 7 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) < 1) match { case true => (-2); case false => A })] }
  type F1[X <: Int, Y <: Int] <: Int = ((Tuple1[(-1)] match { case Tuple1[v866] => ((v866 == v866) match { case true => (-2) }) }) == (-1)) match { case true => 7; case false => 0 }
  type F2[X <: Int, Y <: Int] = SafeMod[(Tuple1[Y] match { case Tuple1[v570] => (Tuple1[0] match { case Tuple1[v387] => ((v387 == v387) match { case true => (-2) }) }) }), X]
  type F3[X <: Int, Y <: Int] <: Int = Y match { case 0 => F2[0, X]; case 1 => (SafeDiv[3, (-2)] + (Tuple1[3] match { case Tuple1[v596] => ((v596 == v596) match { case true => 7 }) })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Y match { case 0 => SafeMod[(-2), 0]; case 1 => 6 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 6]
  val closedCheck1 = summon[F3[0, 1] =:= 6]
  val closedCheck2 = summon[F3[2, 1] =:= 6]
  val rtloCheck2 = summon[Resf3_0[1] =:= 6]
