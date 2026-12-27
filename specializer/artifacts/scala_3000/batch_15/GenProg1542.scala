package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1542:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n % (3 match { case 0 => 2; case 1 => 2; case w60 => 1 }))) })
  def f1(x: Int, y: Int): Int = f0((h1model((-1)) + (7 % (-1))), ((0 * 0) match { case 0 => x; case 1 => 3 }))
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = h2impl({ val v433: Int = h2impl((-2), 0); y }, x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[N, (Tuple1[3] match { case Tuple1[0] => 2; case Tuple1[1] => 2; case Tuple1[w60] => 1 })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[(H1[(-1)] + SafeMod[7, (-1)]), ((0 * 0) match { case 0 => X; case 1 => 3 })]
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Tuple1[H2[(-2), 0]] match { case Tuple1[v433] => ((v433 == v433) match { case true => Y }) }), X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(Tuple1[H2[(-2), 0]] match { case Tuple1[v433_1] => ((v433_1 == v433_1) match { case true => Y }) }), 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-8)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 10]
