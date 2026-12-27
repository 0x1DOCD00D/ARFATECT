package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2878:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((1 match { case 0 => 0; case 1 => 7; case w400 => 2 }))) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => y; case 1 => (f0((-1), 1) match { case 0 => y; case 1 => (true match { case true => 0; case false => 2 }); case w845 => x }) })
  def f2(x: Int, y: Int): Int = (h2impl(1, 2) + ((!false) match { case true => 1; case false => { val v89: Int = 1; 7 } }))
  def f3(x: Int, y: Int): Int = (((true && true) || (3 <= 0)) match { case true => { val v323: Int = (1 - 3); h2impl((-1), 1) }; case false => 0 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w400] => 2 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Y match { case 0 => Y; case 1 => (Tuple1[F0[H1, (-1), 1]] match { case Tuple1[0] => Y; case Tuple1[1] => (true match { case true => 0; case false => 2 }); case Tuple1[w845] => X }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[1, 2] + (![false] match { case true => 1; case false => (Tuple1[1] match { case Tuple1[v89] => ((v89 == v89) match { case true => 7 }) }) }))
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((true && true) || (3 <= 0)) match { case true => (Tuple1[(1 - 3)] match { case Tuple1[v323] => ((v323 == v323) match { case true => H2[(-1), 1] }) }); case false => 0 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-1), 1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-4)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-4)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-4)]
