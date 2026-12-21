package arfatect.gen.batch04

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0484:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (-1)) })
  def f1(x: Int, y: Int): Int = (((false || true) || (0 < 7)) match { case true => (0 match { case 0 => y; case 1 => y }); case false => h2impl((7 / (-1)), { val v658: Int = 3; 2 }) })
  def f2(x: Int, y: Int): Int = f0({ val v767: Int = h1model(3); y }, ((1 <= 2) match { case true => h1model((-2)); case false => (0 % 0) }))
  def f3(x: Int, y: Int): Int = ((-2) % (h2impl(2, 7) % { val v790: Int = 2; 3 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (-1)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((false || true) || (0 < 7)) match { case true => (0 match { case 0 => Y; case 1 => Y }); case false => H2[SafeDiv[7, (-1)], (Tuple1[3] match { case Tuple1[v658] => ((v658 == v658) match { case true => 2 }) })] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[(Tuple1[H1[3]] match { case Tuple1[v767] => ((v767 == v767) match { case true => Y }) }), ((1 <= 2) match { case true => H1[(-2)]; case false => SafeMod[0, 0] })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(-2), SafeMod[H2[2, 7], (Tuple1[2] match { case Tuple1[v790] => ((v790 == v790) match { case true => 3 }) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = SafeMod[(-2), SafeMod[H2[2, 7], 3]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
