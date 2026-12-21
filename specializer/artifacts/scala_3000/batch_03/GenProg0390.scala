package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0390:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = h1model(((!true) match { case true => { val v46: Int = (-1); (-1) }; case false => h2impl((-2), 0) }))
  def f2(x: Int, y: Int): Int = f0(((1 + 0) * x), ((!false) match { case true => (0 + 2); case false => 7 }))
  def f3(x: Int, y: Int): Int = (y match { case 0 => ((false || true) match { case true => { val v577: Int = 1; 7 }; case false => 0 }); case 1 => 2; case w466 => (f1(0, 0) * ((-2) / 7)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H1[(![true] match { case true => (Tuple1[(-1)] match { case Tuple1[v46] => ((v46 == v46) match { case true => (-1) }) }); case false => H2[(-2), 0] })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, ((1 + 0) * X), (![false] match { case true => (0 + 2); case false => 7 })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => ((false || true) match { case true => (Tuple1[1] match { case Tuple1[v577] => ((v577 == v577) match { case true => 7 }) }); case false => 0 }); case Tuple1[1] => 2; case Tuple1[w466] => (F1[H1, H2, 0, 0] * SafeDiv[(-2), 7]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w466_1] => (H1[H2[(-2), 0]] * 0) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 2]
