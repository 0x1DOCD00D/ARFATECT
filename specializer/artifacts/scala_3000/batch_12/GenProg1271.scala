package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1271:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((false match { case true => (-2); case false => 0 }))) })
  def f1(x: Int, y: Int): Int = ((((-2) < (-1)) match { case true => 2; case false => y }) % ((7 % (-2)) match { case 0 => y; case 1 => h2impl(3, (-1)); case w897 => h2impl(2, (-2)) }))
  def f2(x: Int, y: Int): Int = (0 % 7)
  def f3(x: Int, y: Int): Int = h2impl(h2impl({ val v406: Int = (-2); 0 }, x), ({ val v762: Int = (-1); 7 } / h2impl(3, 1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(false match { case true => (-2); case false => 0 })]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(((-2) < (-1)) match { case true => 2; case false => Y }), (Tuple1[SafeMod[7, (-2)]] match { case Tuple1[0] => Y; case Tuple1[1] => H2[3, (-1)]; case Tuple1[w897] => H2[2, (-2)] })]
  type F2[X <: Int, Y <: Int] = SafeMod[0, 7]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[H2[(Tuple1[(-2)] match { case Tuple1[v406] => ((v406 == v406) match { case true => 0 }) }), X], SafeDiv[(Tuple1[(-1)] match { case Tuple1[v762] => ((v762 == v762) match { case true => 7 }) }), H2[3, 1]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H2[0, 2], SafeDiv[7, H2[3, 1]]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-6)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-6)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-6)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-6)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-6)]
