package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0325:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((true || false) match { case true => (false match { case true => 1; case false => (-1) }); case false => (2 * 2) })) })
  def f1(x: Int, y: Int): Int = 2
  def f2(x: Int, y: Int): Int = ((h2impl(0, (-2)) + h1model(0)) match { case 0 => ((3 match { case 0 => (-1); case 1 => 3; case w928 => 3 }) + (1 - 3)); case 1 => ((!false) match { case true => ((-2) / 7); case false => 7 }); case w819 => y })
  def f3(x: Int, y: Int): Int = { val v985: Int = h1model(y); ({ val v717: Int = (-2); (-1) } - y) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((true || false) match { case true => (false match { case true => 1; case false => (-1) }); case false => (2 * 2) })] }
  type F1[X <: Int, Y <: Int] = 2
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(H2[0, (-2)] + H1[0])] match { case Tuple1[0] => ((Tuple1[3] match { case Tuple1[0] => (-1); case Tuple1[1] => 3; case Tuple1[w928] => 3 }) + (1 - 3)); case Tuple1[1] => (![false] match { case true => SafeDiv[(-2), 7]; case false => 7 }); case Tuple1[w819] => Y }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[Y]] match { case Tuple1[v985] => ((v985 == v985) match { case true => ((Tuple1[(-2)] match { case Tuple1[v717] => ((v717 == v717) match { case true => (-1) }) }) - Y) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[Y]] match { case Tuple1[v985_1] => ((v985_1 == v985_1) match { case true => ((-1) - Y) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
