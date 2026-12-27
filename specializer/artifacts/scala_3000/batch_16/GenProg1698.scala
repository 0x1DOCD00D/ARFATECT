package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1698:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (7 / (-1))) })
  def f1(x: Int, y: Int): Int = f0(h2impl({ val v836: Int = (-1); 2 }, h2impl((-2), 0)), (h2impl(3, 0) + (-2)))
  def f2(x: Int, y: Int): Int = h2impl(f1({ val v847: Int = (-2); 3 }, x), ({ val v282: Int = 0; 1 } - 7))
  def f3(x: Int, y: Int): Int = f1((y + ((-1) + 7)), h1model({ val v134: Int = (-2); 1 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[7, (-1)]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2[(Tuple1[(-1)] match { case Tuple1[v836] => ((v836 == v836) match { case true => 2 }) }), H2[(-2), 0]], (H2[3, 0] + (-2))]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F1[H2, (Tuple1[(-2)] match { case Tuple1[v847] => ((v847 == v847) match { case true => 3 }) }), X], ((Tuple1[0] match { case Tuple1[v282] => ((v282 == v282) match { case true => 1 }) }) - 7)]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, (Y + ((-1) + 7)), H1[(Tuple1[(-2)] match { case Tuple1[v134] => ((v134 == v134) match { case true => 1 }) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Y + 6)] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[H1[1]] match { case Tuple1[y_2] => ((y_2 == y_2) match { case true => (Tuple1[H2[2, H2[(-2), 0]]] match { case Tuple1[n_3] => ((n_3 == n_3) match { case true => (Tuple1[(H2[3, 0] + (-2))] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => ((n_3 <= 0) match { case true => a_4; case false => Resf0_0[(n_3 - 1)] }) }) }) }) }) }) }) }) }
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => (-7); case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-7)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-7)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-7)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-7)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-7)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-7)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-7)]
