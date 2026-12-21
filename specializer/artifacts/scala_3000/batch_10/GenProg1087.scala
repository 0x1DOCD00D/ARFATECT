package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1087:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) + 7) + h1model(3))) })
  def f1(x: Int, y: Int): Int = ({ val v733: Int = x; (3 match { case 0 => 1; case 1 => 0; case w809 => 7 }) } match { case 0 => y; case 1 => 0; case w760 => 0 })
  def f2(x: Int, y: Int): Int = (y % { val v695: Int = (false match { case true => 7; case false => 0 }); 2 })
  def f3(x: Int, y: Int): Int = f0(f1((7 match { case 0 => 0; case 1 => 0; case w888 => 3 }), (false match { case true => 2; case false => 7 })), (0 / x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (((-1) + 7) + H1[3])] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[X] match { case Tuple1[v733] => (Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => 0; case Tuple1[w809] => 7 }) })] match { case Tuple1[0] => Y; case Tuple1[1] => 0; case Tuple1[w760] => 0 }
  type F2[X <: Int, Y <: Int] = SafeMod[Y, (Tuple1[(false match { case true => 7; case false => 0 })] match { case Tuple1[v695] => 2 })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, F1[(Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w888] => 3 }), (false match { case true => 2; case false => 7 })], SafeDiv[0, X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
