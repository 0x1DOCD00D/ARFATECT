package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1599:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h1model(1))) })
  def f1(x: Int, y: Int): Int = (((1 < (-2)) match { case true => y; case false => y }) + 7)
  def f2(x: Int, y: Int): Int = ({ val v554: Int = { val v573: Int = 0; 1 }; { val v469: Int = 0; 2 } } match { case 0 => ((3 + 2) match { case 0 => f1(3, 2); case 1 => (true match { case true => 3; case false => 3 }); case w182 => ((-2) match { case 0 => 0; case 1 => 7; case w232 => (-2) }) }); case 1 => x })
  def f3(x: Int, y: Int): Int = f0(x, f0((2 + 2), (7 * 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[H1[1]]] }
  type F1[X <: Int, Y <: Int] = (((1 < (-2)) match { case true => Y; case false => Y }) + 7)
  type F2[X <: Int, Y <: Int] <: Int = (Tuple1[(Tuple1[0] match { case Tuple1[v573] => ((v573 == v573) match { case true => 1 }) })] match { case Tuple1[v554] => (Tuple1[0] match { case Tuple1[v469] => ((v469 == v469) match { case true => 2 }) }) }) match { case 0 => (Tuple1[(3 + 2)] match { case Tuple1[0] => F1[3, 2]; case Tuple1[1] => (true match { case true => 3; case false => 3 }); case Tuple1[w182] => (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w232] => (-2) }) }); case 1 => X }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, X, F0[H1, (2 + 2), (7 * 0)]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[H1[1]]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H1[H1[1]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H1[H1[1]]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H1[H1[1]]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => a_4 }) }) }) }) }) }) }) })] match { case Tuple1[a_5] => (Tuple1[H1[H1[1]]] match { case Tuple1[a_6] => ((a_6 == a_6) match { case true => (Tuple1[H1[H1[1]]] match { case Tuple1[a_7] => ((a_7 == a_7) match { case true => a_7 }) }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 1]
