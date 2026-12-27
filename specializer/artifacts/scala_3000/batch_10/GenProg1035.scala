package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1035:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v207: Int = 2; 7 }) })
  def f1(x: Int, y: Int): Int = ((h2impl(0, 7) match { case 0 => h2impl((-2), 0); case 1 => (2 + 1); case w550 => f0(1, 2) }) * h2impl(y, 0))
  def f2(x: Int, y: Int): Int = { val v355: Int = ((false match { case true => 2; case false => 1 }) match { case 0 => f0(7, 2); case 1 => f0(2, 0) }); ((true match { case true => 3; case false => 2 }) % 2) }
  def f3(x: Int, y: Int): Int = (h2impl(1, x) * (3 / f2(7, 0)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[2] match { case Tuple1[v207] => ((v207 == v207) match { case true => 7 }) })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[H2[0, 7]] match { case Tuple1[0] => H2[(-2), 0]; case Tuple1[1] => (2 + 1); case Tuple1[w550] => F0[1, 2] }) * H2[Y, 0])
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((false match { case true => 2; case false => 1 }) match { case 0 => F0[7, 2]; case 1 => F0[2, 0] })] match { case Tuple1[v355] => SafeMod[(true match { case true => 3; case false => 2 }), 2] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[1, X] * SafeDiv[3, F2[7, 0]])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H2[1, 2] * 3)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 12]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 9]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 3]
