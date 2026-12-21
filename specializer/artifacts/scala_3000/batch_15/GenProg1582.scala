package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1582:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl({ val v700: Int = 2; 1 }, n)) })
  def f1(x: Int, y: Int): Int = ((y + h1model(1)) + h1model(y))
  def f2(x: Int, y: Int): Int = f0({ val v430: Int = f1((-2), 2); 0 }, ((2 < 0) match { case true => y; case false => (false match { case true => 0; case false => 3 }) }))
  def f3(x: Int, y: Int): Int = f2((-1), (f0(3, (-1)) * y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(Tuple1[2] match { case Tuple1[v700] => ((v700 == v700) match { case true => 1 }) }), N]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Y + H1[1]) + H1[Y])
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, (Tuple1[F1[H1, (-2), 2]] match { case Tuple1[v430] => ((v430 == v430) match { case true => 0 }) }), ((2 < 0) match { case true => Y; case false => (false match { case true => 0; case false => 3 }) })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H1, H2, (-1), (F0[H2, 3, (-1)] * Y)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[H2[1, 3]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H2[1, 2]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H2[1, 1]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => a_3 }) }) }) }) }) }) * Y)] match { case Tuple1[y_4] => ((y_4 == y_4) match { case true => (Tuple1[(Tuple1[((2 + H1[1]) + H1[2])] match { case Tuple1[v430_5] => ((v430_5 == v430_5) match { case true => 0 }) })] match { case Tuple1[n_6] => ((n_6 <= 0) match { case true => 3; case false => Resf0_0[H2, (n_6 - 1), H2[1, n_6]] }) }) }) }
  type Resf0_0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H2, (N - 1), H2[1, N]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 3]
