package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1716:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false && false) match { case true => (0 match { case 0 => (-1); case 1 => (-2); case w656 => 0 }); case false => (-2) })) })
  def f1(x: Int, y: Int): Int = f0(y, h2impl(f0(0, 7), h2impl(0, 0)))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = { val v809: Int = f1(h2impl(2, 0), { val v20: Int = 1; 0 }); y }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((false && false) match { case true => (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => (-2); case Tuple1[w656] => 0 }); case false => (-2) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[Y, H2[F0[0, 7], H2[0, 0]]]
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[H2, H2[2, 0], (Tuple1[1] match { case Tuple1[v20] => ((v20 == v20) match { case true => 0 }) })]] match { case Tuple1[v809] => ((v809 == v809) match { case true => Y }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[2, 0]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[H2[7, H2[0, 0]]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => a_2 }) }) }) })] match { case Tuple1[v809_3] => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
