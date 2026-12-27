package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0327:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) / (-2)) / h2impl(2, 7))) })
  def f1(x: Int, y: Int): Int = 1
  def f2(x: Int, y: Int): Int = ((!false) match { case true => (0 * 2); case false => 3 })
  def f3(x: Int, y: Int): Int = (((-1) <= (7 match { case 0 => 2; case 1 => 7; case w272 => 0 })) match { case true => ((0 match { case 0 => 0; case 1 => (-2); case w318 => (-2) }) match { case 0 => y; case 1 => ((-1) / 2); case w843 => { val v447: Int = 3; 7 } }); case false => h1model(0) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), SafeDiv[SafeDiv[(-2), (-2)], H2[2, 7]]] }
  type F1[X <: Int, Y <: Int] = 1
  type F2[X <: Int, Y <: Int] <: Int = ![false] match { case true => (0 * 2); case false => 3 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((-1) <= (Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w272] => 0 })) match { case true => (Tuple1[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w318] => (-2) })] match { case Tuple1[0] => Y; case Tuple1[1] => SafeDiv[(-1), 2]; case Tuple1[w843] => (Tuple1[3] match { case Tuple1[v447] => ((v447 == v447) match { case true => 7 }) }) }); case false => H1[0] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
