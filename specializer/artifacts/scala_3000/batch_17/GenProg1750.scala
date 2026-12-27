package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1750:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model({ val v708: Int = 3; 3 })) })
  def f1(x: Int, y: Int): Int = { val v77: Int = ((1 match { case 0 => 3; case 1 => 7; case w931 => 7 }) % x); (f0(0, (-2)) match { case 0 => f0(0, 7); case 1 => ((-2) match { case 0 => 1; case 1 => 7; case w219 => 1 }); case w298 => ((-2) match { case 0 => 7; case 1 => (-1); case w993 => 0 }) }) }
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = h2impl((((-2) == (-2)) match { case true => (true match { case true => 0; case false => 1 }); case false => (1 match { case 0 => (-1); case 1 => 1 }) }), 1)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[3] match { case Tuple1[v708] => ((v708 == v708) match { case true => 3 }) })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[SafeMod[(Tuple1[1] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w931] => 7 }), X]] match { case Tuple1[v77] => ((v77 == v77) match { case true => (Tuple1[F0[H1, 0, (-2)]] match { case Tuple1[0] => F0[H1, 0, 7]; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w219] => 1 }); case Tuple1[w298] => (Tuple1[(-2)] match { case Tuple1[0] => 7; case Tuple1[1] => (-1); case Tuple1[w993] => 0 }) }) }) }
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(((-2) == (-2)) match { case true => (true match { case true => 0; case false => 1 }); case false => (1 match { case 0 => (-1); case 1 => 1 }) }), 1]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[0, 1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
