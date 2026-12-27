package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2084:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(h2impl(7, (-2)))) })
  def f1(x: Int, y: Int): Int = ((!(1 <= 3)) match { case true => h2impl(x, y); case false => y })
  def f2(x: Int, y: Int): Int = { val v27: Int = 1; ((-1) / (false match { case true => (-1); case false => 7 })) }
  def f3(x: Int, y: Int): Int = h1model(f1(((-1) % 7), f1(3, 3)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, H2, (N - 1), H1[H2[7, (-2)]]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![(1 <= 3)] match { case true => H2[X, Y]; case false => Y }
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v27] => ((v27 == v27) match { case true => SafeDiv[(-1), (false match { case true => (-1); case false => 7 })] }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[F1[H2, SafeMod[(-1), 7], F1[H2, 3, 3]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[3]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 6]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 6]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 6]
