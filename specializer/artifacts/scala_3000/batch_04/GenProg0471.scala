package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0471:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = { val v503: Int = y; { val v753: Int = x; v753 } }
  def f2(x: Int, y: Int): Int = (f1((true match { case true => 0; case false => 7 }), { val v343: Int = 2; 0 }) match { case 0 => { val v396: Int = x; y }; case 1 => ((true && true) match { case true => 0; case false => { val v786: Int = 0; 1 } }); case w271 => y })
  def f3(x: Int, y: Int): Int = ((!(0 < 3)) match { case true => { val v762: Int = x; y }; case false => (x match { case 0 => f0((-1), (-1)); case 1 => h1model(1); case w908 => { val v442: Int = 0; 7 } }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v503] => (Tuple1[X] match { case Tuple1[v753] => v753 }) }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[F1[(true match { case true => 0; case false => 7 }), (Tuple1[2] match { case Tuple1[v343] => ((v343 == v343) match { case true => 0 }) })]] match { case Tuple1[0] => (Tuple1[X] match { case Tuple1[v396] => Y }); case Tuple1[1] => ((true && true) match { case true => 0; case false => (Tuple1[0] match { case Tuple1[v786] => ((v786 == v786) match { case true => 1 }) }) }); case Tuple1[w271] => Y }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(0 < 3)] match { case true => (Tuple1[X] match { case Tuple1[v762] => Y }); case false => (Tuple1[X] match { case Tuple1[0] => F0[(-1), (-1)]; case Tuple1[1] => H1[1]; case Tuple1[w908] => (Tuple1[0] match { case Tuple1[v442] => ((v442 == v442) match { case true => 7 }) }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
