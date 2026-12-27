package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2481:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((true match { case true => 0; case false => 0 }), ((-1) % 3))) })
  def f1(x: Int, y: Int): Int = f0({ val v994: Int = (2 * 0); (0 - (-2)) }, y)
  def f2(x: Int, y: Int): Int = { val v945: Int = ((2 * 0) + h1model(0)); (f1(0, 1) % { val v145: Int = 1; 3 }) }
  def f3(x: Int, y: Int): Int = f2(1, h2impl({ val v369: Int = 7; 0 }, x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(true match { case true => 0; case false => 0 }), SafeMod[(-1), 3]]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, (Tuple1[(2 * 0)] match { case Tuple1[v994] => ((v994 == v994) match { case true => (0 - (-2)) }) }), Y]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((2 * 0) + H1[0])] match { case Tuple1[v945] => ((v945 == v945) match { case true => SafeMod[F1[H2, 0, 1], (Tuple1[1] match { case Tuple1[v145] => ((v145 == v145) match { case true => 3 }) })] }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H1, H2, 1, H2[(Tuple1[7] match { case Tuple1[v369] => ((v369 == v369) match { case true => 0 }) }), X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[0, 2]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => (Tuple1[(0 + H1[0])] match { case Tuple1[v945_2] => ((v945_2 == v945_2) match { case true => SafeMod[(Tuple1[H2[0, (-1)]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => (Tuple1[H2[0, (-1)]] match { case Tuple1[a_4] => ((a_4 == a_4) match { case true => a_4 }) }) }) }), 3] }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 1]
