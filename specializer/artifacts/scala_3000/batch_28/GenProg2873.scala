package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2873:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = (0 / ((1 / 0) / y))
  def f2(x: Int, y: Int): Int = (((0 match { case 0 => 2; case 1 => 0 }) + (2 * 0)) match { case 0 => h2impl(x, (0 match { case 0 => 0; case 1 => 0; case w78 => 0 })); case 1 => ((-2) - (2 + 0)); case w830 => f1(f0(3, (-2)), (0 - (-2))) })
  def f3(x: Int, y: Int): Int = h2impl(((true match { case true => 0; case false => 0 }) match { case 0 => x; case 1 => h1model(0) }), ((false match { case true => (-2); case false => 7 }) match { case 0 => y; case 1 => (-2); case w220 => (-2) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = SafeDiv[0, SafeDiv[SafeDiv[1, 0], Y]]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 match { case 0 => 2; case 1 => 0 }) + (2 * 0))] match { case Tuple1[0] => H2[X, (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w78] => 0 })]; case Tuple1[1] => ((-2) - (2 + 0)); case Tuple1[w830] => F1[F0[3, (-2)], (0 - (-2))] }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((true match { case true => 0; case false => 0 }) match { case 0 => X; case 1 => H1[0] }), (Tuple1[(false match { case true => (-2); case false => 7 })] match { case Tuple1[0] => Y; case Tuple1[1] => (-2); case Tuple1[w220] => (-2) })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, (-2)]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 8]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 8]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 8]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 8]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 8]
