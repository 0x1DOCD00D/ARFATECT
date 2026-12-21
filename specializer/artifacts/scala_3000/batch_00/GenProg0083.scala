package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0083:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((3 * 2), a)) })
  def f1(x: Int, y: Int): Int = { val v721: Int = h2impl((3 % 7), { val v891: Int = 7; 2 }); y }
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((2 / 7) match { case 0 => x; case 1 => (false match { case true => 3; case false => 0 }); case w998 => { val v419: Int = 0; 1 } }) - { val v747: Int = f1(7, 0); h1model(3) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(3 * 2), A]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H2[SafeMod[3, 7], (Tuple1[7] match { case Tuple1[v891] => ((v891 == v891) match { case true => 2 }) })]] match { case Tuple1[v721] => ((v721 == v721) match { case true => Y }) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[SafeDiv[2, 7]] match { case Tuple1[0] => X; case Tuple1[1] => (false match { case true => 3; case false => 0 }); case Tuple1[w998] => (Tuple1[0] match { case Tuple1[v419] => ((v419 == v419) match { case true => 1 }) }) }) - (Tuple1[F1[H2, 7, 0]] match { case Tuple1[v747] => ((v747 == v747) match { case true => H1[3] }) }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (2 - (Tuple1[(Tuple1[H2[3, 2]] match { case Tuple1[v721_1] => ((v721_1 == v721_1) match { case true => 0 }) })] match { case Tuple1[v747_2] => H1[3] }))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-7)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-6)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-4)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-4)]
