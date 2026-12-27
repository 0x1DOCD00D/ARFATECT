package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0163:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((0 match { case 0 => 0; case 1 => 3; case w417 => (-2) }))) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = h2impl(((true && true) match { case true => (false match { case true => 3; case false => (-2) }); case false => (0 - 0) }), ((0 != 0) match { case true => ((-1) match { case 0 => 1; case 1 => (-1) }); case false => y }))
  def f3(x: Int, y: Int): Int = (f0((-2), (false match { case true => (-1); case false => (-2) })) % f1(h1model(1), f0(0, 2)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w417] => (-2) })]] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((true && true) match { case true => (false match { case true => 3; case false => (-2) }); case false => (0 - 0) }), ((0 != 0) match { case true => ((-1) match { case 0 => 1; case 1 => (-1) }); case false => Y })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F0[H1, (-2), (false match { case true => (-1); case false => (-2) })], F1[H1[1], F0[H1, 0, 2]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[(-2), (Tuple1[H1[1]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => x_1 }) })]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
