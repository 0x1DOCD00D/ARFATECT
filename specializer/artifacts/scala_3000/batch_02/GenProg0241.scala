package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0241:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = (h1model(f0(1, 0)) match { case 0 => (((-2) <= 3) match { case true => f0((-1), 3); case false => { val v672: Int = 3; 1 } }); case 1 => h2impl(y, (true match { case true => 1; case false => (-2) })); case w111 => 0 })
  def f2(x: Int, y: Int): Int = f0(0, f0(x, x))
  def f3(x: Int, y: Int): Int = f1((-2), f0(y, 0))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[F0[1, 0]]] match { case Tuple1[0] => (((-2) <= 3) match { case true => F0[(-1), 3]; case false => (Tuple1[3] match { case Tuple1[v672] => ((v672 == v672) match { case true => 1 }) }) }); case Tuple1[1] => H2[Y, (true match { case true => 1; case false => (-2) })]; case Tuple1[w111] => 0 }
  type F2[X <: Int, Y <: Int] = F0[0, F0[X, X]]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, H2, (-2), F0[Y, 0]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[((Y <= 0) match { case true => 0; case false => Resf0_0[(Y - 1)] })] match { case Tuple1[y_1] => (Tuple1[H1[1]] match { case Tuple1[0] => 3; case Tuple1[1] => H2[y_1, 1]; case Tuple1[w111_2] => 0 }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 1; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 0]
