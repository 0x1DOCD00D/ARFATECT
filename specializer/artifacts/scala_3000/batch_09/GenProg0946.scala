package arfatect.gen.batch09

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0946:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v295: Int = (true match { case true => 2; case false => 3 }); (2 % 7) }) })
  def f1(x: Int, y: Int): Int = { val v995: Int = x; h2impl((-1), h2impl((-1), 2)) }
  def f2(x: Int, y: Int): Int = ((y == x) match { case true => ((!false) match { case true => (0 - 3); case false => y }); case false => ((2 match { case 0 => 3; case 1 => 2; case w942 => 1 }) / (true match { case true => 7; case false => 1 })) })
  def f3(x: Int, y: Int): Int = f2(((true && false) match { case true => f1(2, (-1)); case false => (true match { case true => 0; case false => 1 }) }), ((7 != 1) match { case true => y; case false => 2 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(true match { case true => 2; case false => 3 })] match { case Tuple1[v295] => SafeMod[2, 7] })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v995] => H2[(-1), H2[(-1), 2]] }
  type F2[X <: Int, Y <: Int] <: Int = (Y == X) match { case true => (![false] match { case true => (0 - 3); case false => Y }); case false => SafeDiv[(Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 2; case Tuple1[w942] => 1 }), (true match { case true => 7; case false => 1 })] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[((true && false) match { case true => F1[H2, 2, (-1)]; case false => (true match { case true => 0; case false => 1 }) }), ((7 != 1) match { case true => Y; case false => 2 })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y == 0) match { case true => (-3); case false => 0 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
