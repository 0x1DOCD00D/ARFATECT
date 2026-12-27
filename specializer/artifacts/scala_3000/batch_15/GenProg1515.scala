package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1515:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(7) match { case 0 => a; case 1 => 3 })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (7 match { case 0 => y; case 1 => h2impl({ val v383: Int = 2; (-1) }, { val v343: Int = 1; 1 }); case w296 => ((0 != (-2)) match { case true => (true match { case true => 2; case false => 0 }); case false => (false match { case true => 2; case false => 7 }) }) })
  def f3(x: Int, y: Int): Int = { val v392: Int = x; { val v706: Int = 0; h1model(0) } }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[7] match { case 0 => A; case 1 => 3 })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[7] match { case Tuple1[0] => Y; case Tuple1[1] => H2[(Tuple1[2] match { case Tuple1[v383] => ((v383 == v383) match { case true => (-1) }) }), (Tuple1[1] match { case Tuple1[v343] => ((v343 == v343) match { case true => 1 }) })]; case Tuple1[w296] => ((0 != (-2)) match { case true => (true match { case true => 2; case false => 0 }); case false => (false match { case true => 2; case false => 7 }) }) }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v392] => (Tuple1[0] match { case Tuple1[v706] => ((v706 == v706) match { case true => H1[0] }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
