package arfatect.gen.batch24

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2406:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-2) < 0) match { case true => h2impl((-1), (-2)); case false => { val v600: Int = 3; 0 } })) })
  def f1(x: Int, y: Int): Int = f0(y, x)
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = f1(((0 == 1) match { case true => h2impl(0, (-2)); case false => x }), { val v783: Int = f2(7, (-1)); 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (((-2) < 0) match { case true => H2[(-1), (-2)]; case false => (Tuple1[3] match { case Tuple1[v600] => ((v600 == v600) match { case true => 0 }) }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, Y, X]
  type F2[X <: Int, Y <: Int] = Y
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, ((0 == 1) match { case true => H2[0, (-2)]; case false => X }), (Tuple1[F2[7, (-1)]] match { case Tuple1[v783] => ((v783 == v783) match { case true => 3 }) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[(-1), (-2)]] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => (Tuple1[H2[(-1), (-2)]] match { case Tuple1[a_2] => ((a_2 == a_2) match { case true => (Tuple1[H2[(-1), (-2)]] match { case Tuple1[a_3] => ((a_3 == a_3) match { case true => a_3 }) }) }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
