package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2798:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v936: Int = (0 % 3); (0 match { case 0 => (-1); case 1 => 1; case w161 => 0 }) }) })
  def f1(x: Int, y: Int): Int = (h1model(f0(0, (-2))) match { case 0 => y; case 1 => { val v8: Int = (7 - 0); x } })
  def f2(x: Int, y: Int): Int = { val v92: Int = ((-1) / f0(0, 1)); h1model(f1(0, 1)) }
  def f3(x: Int, y: Int): Int = 0

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[SafeMod[0, 3]] match { case Tuple1[v936] => ((v936 == v936) match { case true => (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 1; case Tuple1[w161] => 0 }) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = H1[F0[0, (-2)]] match { case 0 => Y; case 1 => (Tuple1[(7 - 0)] match { case Tuple1[v8] => ((v8 == v8) match { case true => X }) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(-1), F0[0, 1]]] match { case Tuple1[v92] => ((v92 == v92) match { case true => H1[F1[H1, 0, 1]] }) }
  type F3[X <: Int, Y <: Int] = 0
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
