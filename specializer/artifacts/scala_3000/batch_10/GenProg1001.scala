package arfatect.gen.batch10

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1001:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((false match { case true => 7; case false => 7 }))) })
  def f1(x: Int, y: Int): Int = h2impl(((!false) match { case true => (2 / 7); case false => f0(0, 2) }), y)
  def f2(x: Int, y: Int): Int = { val v344: Int = (y - 7); v344 }
  def f3(x: Int, y: Int): Int = { val v223: Int = (h1model(3) match { case 0 => f0(0, 0); case 1 => x; case w77 => y }); f1((0 % 7), (0 - 0)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(false match { case true => 7; case false => 7 })]] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(![false] match { case true => SafeDiv[2, 7]; case false => F0[H1, 0, 2] }), Y]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Y - 7)] match { case Tuple1[v344] => ((v344 == v344) match { case true => v344 }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[3]] match { case Tuple1[0] => F0[H1, 0, 0]; case Tuple1[1] => X; case Tuple1[w77] => Y })] match { case Tuple1[v223] => F1[H1, H2, SafeMod[0, 7], (0 - 0)] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H1[3]] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w77_1] => Y })] match { case Tuple1[v223_2] => H2[0, 0] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 0]
