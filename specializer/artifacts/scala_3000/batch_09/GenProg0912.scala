package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0912:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a / h2impl(1, 0))) })
  def f1(x: Int, y: Int): Int = ((!(!true)) match { case true => h2impl(f0((-1), 3), (-1)); case false => (y * (1 match { case 0 => 7; case 1 => 0; case w787 => 0 })) })
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = { val v553: Int = f0(x, (7 match { case 0 => 7; case 1 => (-2); case w902 => 0 })); f1(2, h2impl(3, (-2))) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), SafeDiv[A, H2[1, 0]]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![![true]] match { case true => H2[F0[H2, (-1), 3], (-1)]; case false => (Y * (Tuple1[1] match { case Tuple1[0] => 7; case Tuple1[1] => 0; case Tuple1[w787] => 0 })) }
  type F2[X <: Int, Y <: Int] = X
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H2, X, (Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => (-2); case Tuple1[w902] => 0 })]] match { case Tuple1[v553] => ((v553 == v553) match { case true => F1[H2, 2, H2[3, (-2)]] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[SafeDiv[0, H2[1, 0]]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[SafeDiv[a_1, H2[1, 0]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => a_2 }) }) }) })] match { case Tuple1[v553_3] => (Tuple1[H2[3, (-2)]] match { case Tuple1[y_4] => ((y_4 == y_4) match { case true => H2[3, (-1)] }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 10]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 10]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 10]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 10]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 10]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 10]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 10]
