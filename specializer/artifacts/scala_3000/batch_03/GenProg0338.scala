package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0338:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((true match { case true => 1; case false => 7 }))) })
  def f1(x: Int, y: Int): Int = h2impl(f0((0 % 1), (2 % 7)), { val v76: Int = f0(0, 2); 2 })
  def f2(x: Int, y: Int): Int = (((7 * 1) - y) * x)
  def f3(x: Int, y: Int): Int = ((!((-2) != (-1))) match { case true => ((!true) match { case true => ((-2) % 2); case false => x }); case false => f1(0, 0) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(true match { case true => 1; case false => 7 })]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F0[H1, SafeMod[0, 1], SafeMod[2, 7]], (Tuple1[F0[H1, 0, 2]] match { case Tuple1[v76] => ((v76 == v76) match { case true => 2 }) })]
  type F2[X <: Int, Y <: Int] = (((7 * 1) - Y) * X)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ![((-2) != (-1))] match { case true => (![true] match { case true => SafeMod[(-2), 2]; case false => X }); case false => F1[H1, H2, 0, 0] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 4]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
