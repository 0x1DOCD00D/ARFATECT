package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1196:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = ((f0(2, 3) / f0(7, 0)) match { case 0 => (2 match { case 0 => (false match { case true => 7; case false => 0 }); case 1 => ((-1) * 1) }); case 1 => y; case w90 => { val v989: Int = w90; (false match { case true => 3; case false => (-2) }) } })
  def f2(x: Int, y: Int): Int = (((false match { case true => 0; case false => 0 }) match { case 0 => y; case 1 => (0 - (-2)); case w716 => 3 }) % ({ val v672: Int = 3; (-1) } / (false match { case true => (-1); case false => (-2) })))
  def f3(x: Int, y: Int): Int = 7

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[F0[H1, 2, 3], F0[H1, 7, 0]]] match { case Tuple1[0] => (2 match { case 0 => (false match { case true => 7; case false => 0 }); case 1 => ((-1) * 1) }); case Tuple1[1] => Y; case Tuple1[w90] => (Tuple1[w90] match { case Tuple1[v989] => (false match { case true => 3; case false => (-2) }) }) }
  type F2[X <: Int, Y <: Int] = SafeMod[(Tuple1[(false match { case true => 0; case false => 0 })] match { case Tuple1[0] => Y; case Tuple1[1] => (0 - (-2)); case Tuple1[w716] => 3 }), SafeDiv[(Tuple1[3] match { case Tuple1[v672] => ((v672 == v672) match { case true => (-1) }) }), (false match { case true => (-1); case false => (-2) })]]
  type F3[X <: Int, Y <: Int] = 7
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
