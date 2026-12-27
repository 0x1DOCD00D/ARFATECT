package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0713:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl(h1model(1), h2impl(7, 0))) })
  def f1(x: Int, y: Int): Int = h2impl(f0(y, (0 - (-2))), ((2 + 7) / (7 match { case 0 => 2; case 1 => (-2); case w877 => 2 })))
  def f2(x: Int, y: Int): Int = (((true match { case true => 1; case false => 0 }) match { case 0 => (-1); case 1 => { val v837: Int = (-1); 7 }; case w6 => (true match { case true => 7; case false => (-2) }) }) + y)
  def f3(x: Int, y: Int): Int = f0(((7 * 0) - y), f0(x, y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H2[H1[1], H2[7, 0]]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F0[H1, H2, Y, (0 - (-2))], SafeDiv[(2 + 7), (Tuple1[7] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w877] => 2 })]]
  type F2[X <: Int, Y <: Int] = ((Tuple1[(true match { case true => 1; case false => 0 })] match { case Tuple1[0] => (-1); case Tuple1[1] => (Tuple1[(-1)] match { case Tuple1[v837] => ((v837 == v837) match { case true => 7 }) }); case Tuple1[w6] => (true match { case true => 7; case false => (-2) }) }) + Y)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H2, ((7 * 0) - Y), F0[H1, H2, X, Y]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(0 - Y)] match { case Tuple1[n_3] => ((n_3 == n_3) match { case true => (Tuple1[(Tuple1[H2[H1[1], H2[7, 0]]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H2[H1[1], H2[7, 0]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => a_2 }) }) }) })] match { case Tuple1[a_4] => ((n_3 <= 0) match { case true => a_4; case false => Resf0_0[H1, H2, (n_3 - 1), H2[H1[1], H2[7, 0]]] }) }) }) }
  type Resf0_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[H1, H2, (N - 1), H2[H1[1], H2[7, 0]]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-27)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-27)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-27)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-27)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-27)]
