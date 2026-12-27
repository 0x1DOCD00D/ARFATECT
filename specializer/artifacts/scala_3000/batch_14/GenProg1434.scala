package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1434:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (1 + n)) })
  def f1(x: Int, y: Int): Int = { val v335: Int = ((!true) match { case true => x; case false => f0((-1), 1) }); f0((false match { case true => 1; case false => (-2) }), h1model((-2))) }
  def f2(x: Int, y: Int): Int = (h1model(0) match { case 0 => y; case 1 => y; case w356 => f0((true match { case true => 0; case false => (-1) }), x) })
  def f3(x: Int, y: Int): Int = f2(7, f1(f1(0, (-1)), h2impl(0, 2)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (1 + N)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(![true] match { case true => X; case false => F0[(-1), 1] })] match { case Tuple1[v335] => F0[(false match { case true => 1; case false => (-2) }), H1[(-2)]] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[0]] match { case Tuple1[0] => Y; case Tuple1[1] => Y; case Tuple1[w356] => F0[(true match { case true => 0; case false => (-1) }), X] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H1, 7, F1[H1, F1[H1, 0, (-1)], H2[0, 2]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[H1[(-2)]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => a_1 }) })] match { case Tuple1[x_2] => (Tuple1[H2[0, 2]] match { case Tuple1[y_3] => ((y_3 == y_3) match { case true => (Tuple1[H1[(-2)]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => a_4 }) }) }) }) })] match { case Tuple1[y_5] => (Tuple1[H1[0]] match { case Tuple1[0] => y_5; case Tuple1[1] => y_5; case Tuple1[w356_6] => 7 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 7]
