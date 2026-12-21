package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1900:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(((-2) - (-1)))) })
  def f1(x: Int, y: Int): Int = { val v78: Int = { val v493: Int = (2 + 7); { val v284: Int = 7; 0 } }; { val v576: Int = v78; h2impl((-1), 1) } }
  def f2(x: Int, y: Int): Int = ((h1model(7) < f1((-2), (-2))) match { case true => f0(((-1) % 3), (false match { case true => 1; case false => 3 })); case false => ((2 / 0) % x) })
  def f3(x: Int, y: Int): Int = ((!false) match { case true => h2impl((-2), { val v30: Int = 1; 3 }); case false => f0(y, (-1)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[((-2) - (-1))]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(2 + 7)] match { case Tuple1[v493] => ((v493 == v493) match { case true => (Tuple1[7] match { case Tuple1[v284] => ((v284 == v284) match { case true => 0 }) }) }) })] match { case Tuple1[v78] => (Tuple1[v78] match { case Tuple1[v576] => H2[(-1), 1] }) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (H1[7] < F1[H2, (-2), (-2)]) match { case true => F0[H1, SafeMod[(-1), 3], (false match { case true => 1; case false => 3 })]; case false => SafeMod[SafeDiv[2, 0], X] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![false] match { case true => H2[(-2), (Tuple1[1] match { case Tuple1[v30] => ((v30 == v30) match { case true => 3 }) })]; case false => F0[H1, Y, (-1)] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-2), 3]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-9)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-9)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-9)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-9)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-9)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-9)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-9)]
