package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0904:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (0 - 0)) })
  def f1(x: Int, y: Int): Int = 7
  def f2(x: Int, y: Int): Int = h2impl((1 match { case 0 => x; case 1 => y }), ((!false) match { case true => ((-2) % 2); case false => y }))
  def f3(x: Int, y: Int): Int = ((((-2) == (-1)) match { case true => ((-2) + 3); case false => h1model(0) }) * { val v618: Int = (2 / 2); (2 + 3) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (0 - 0)] }
  type F1[X <: Int, Y <: Int] = 7
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(1 match { case 0 => X; case 1 => Y }), (![false] match { case true => SafeMod[(-2), 2]; case false => Y })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((((-2) == (-1)) match { case true => ((-2) + 3); case false => H1[0] }) * (Tuple1[SafeDiv[2, 2]] match { case Tuple1[v618] => ((v618 == v618) match { case true => (2 + 3) }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (H1[0] * 5)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-15)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-15)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-15)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-15)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-15)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-15)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-15)]
