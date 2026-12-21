package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1117:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 match { case 0 => (-2); case 1 => 7; case w282 => 2 }) / a)) })
  def f1(x: Int, y: Int): Int = f0(y, h2impl(((-2) match { case 0 => 3; case 1 => 0; case w17 => 7 }), x))
  def f2(x: Int, y: Int): Int = f0((7 match { case 0 => 7; case 1 => y; case w804 => (-2) }), (f1(2, 0) match { case 0 => (true match { case true => 2; case false => 0 }); case 1 => h1model((-2)) }))
  def f3(x: Int, y: Int): Int = h2impl(((!true) match { case true => (1 / (-2)); case false => (true match { case true => 2; case false => (-2) }) }), h2impl((-1), { val v754: Int = (-2); (-2) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[(Tuple1[7] match { case Tuple1[0] => (-2); case Tuple1[1] => 7; case Tuple1[w282] => 2 }), A]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[Y, H2[(Tuple1[(-2)] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w17] => 7 }), X]]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[(Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => Y; case Tuple1[w804] => (-2) }), (F1[H2, 2, 0] match { case 0 => (true match { case true => 2; case false => 0 }); case 1 => H1[(-2)] })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(![true] match { case true => SafeDiv[1, (-2)]; case false => (true match { case true => 2; case false => (-2) }) }), H2[(-1), (Tuple1[(-2)] match { case Tuple1[v754] => ((v754 == v754) match { case true => (-2) }) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, H2[(-1), (-2)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 7]
