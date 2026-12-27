package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1993:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-2) match { case 0 => { val v29: Int = (-1); 1 }; case 1 => ((-1) match { case 0 => 7; case 1 => 2; case w455 => 2 }); case w957 => h2impl(2, (-2)) })) })
  def f1(x: Int, y: Int): Int = (y + (0 + (false match { case true => 1; case false => (-2) })))
  def f2(x: Int, y: Int): Int = (3 match { case 0 => h2impl(2, f0(2, 2)); case 1 => 0; case w661 => { val v375: Int = w661; (-1) } })
  def f3(x: Int, y: Int): Int = ((f2(7, 7) == y) match { case true => h2impl(f2((-2), 0), x); case false => (((-1) != 0) match { case true => (0 match { case 0 => 2; case 1 => (-2); case w758 => 3 }); case false => (3 * 2) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (Tuple1[(-2)] match { case Tuple1[0] => (Tuple1[(-1)] match { case Tuple1[v29] => ((v29 == v29) match { case true => 1 }) }); case Tuple1[1] => (Tuple1[(-1)] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w455] => 2 }); case Tuple1[w957] => H2[2, (-2)] })] }
  type F1[X <: Int, Y <: Int] = (Y + (0 + (false match { case true => 1; case false => (-2) })))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[0] => H2[2, F0[H2, 2, 2]]; case Tuple1[1] => 0; case Tuple1[w661] => (Tuple1[w661] match { case Tuple1[v375] => (-1) }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F2[H2, 7, 7] == Y) match { case true => H2[F2[H2, (-2), 0], X]; case false => (((-1) != 0) match { case true => (Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w758] => 3 }); case false => (3 * 2) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = ((-1) == Y) match { case true => H2[(-1), 2]; case false => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 2]
