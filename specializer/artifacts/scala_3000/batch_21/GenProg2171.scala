package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2171:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((false match { case true => (-1); case false => (-2) }) * h1model(0))) })
  def f1(x: Int, y: Int): Int = f0((-1), 1)
  def f2(x: Int, y: Int): Int = (y / h2impl(x, f0(1, 0)))
  def f3(x: Int, y: Int): Int = h2impl(((!false) match { case true => ((-1) match { case 0 => 3; case 1 => 1; case w95 => 1 }); case false => { val v17: Int = 2; 1 } }), { val v220: Int = ((-2) match { case 0 => 1; case 1 => 7; case w502 => 2 }); x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((false match { case true => (-1); case false => (-2) }) * H1[0])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (-1), 1]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[Y, H2[X, F0[H1, 1, 0]]]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(![false] match { case true => (Tuple1[(-1)] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w95] => 1 }); case false => (Tuple1[2] match { case Tuple1[v17] => ((v17 == v17) match { case true => 1 }) }) }), (Tuple1[(Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w502] => 2 })] match { case Tuple1[v220] => X })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[1, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 1]
