package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0534:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 1) })
  def f1(x: Int, y: Int): Int = { val v380: Int = y; ((0 % 2) match { case 0 => (0 - 0); case 1 => 7 }) }
  def f2(x: Int, y: Int): Int = h1model(((2 < 3) match { case true => f1(0, 2); case false => y }))
  def f3(x: Int, y: Int): Int = (h2impl(x, y) match { case 0 => ((0 + 2) % (true match { case true => 2; case false => 1 })); case 1 => h1model((0 % (-2))); case w645 => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 1] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v380] => (SafeMod[0, 2] match { case 0 => (0 - 0); case 1 => 7 }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[((2 < 3) match { case true => F1[0, 2]; case false => Y })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[X, Y]] match { case Tuple1[0] => SafeMod[(0 + 2), (true match { case true => 2; case false => 1 })]; case Tuple1[1] => H1[SafeMod[0, (-2)]]; case Tuple1[w645] => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[2, Y]] match { case Tuple1[0] => 0; case Tuple1[1] => H1[0]; case Tuple1[w645_1] => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 2]
