package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0323:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a / (3 match { case 0 => 1; case 1 => 2; case w890 => 1 }))) })
  def f1(x: Int, y: Int): Int = f0(7, h2impl((7 + 2), ((-1) match { case 0 => 1; case 1 => 1; case w436 => 3 })))
  def f2(x: Int, y: Int): Int = (0 match { case 0 => 2; case 1 => { val v409: Int = h2impl(1, 7); (0 match { case 0 => (-1); case 1 => (-1); case w484 => 1 }) } })
  def f3(x: Int, y: Int): Int = x

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[A, (Tuple1[3] match { case Tuple1[0] => 1; case Tuple1[1] => 2; case Tuple1[w890] => 1 })]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[7, H2[(7 + 2), (Tuple1[(-1)] match { case Tuple1[0] => 1; case Tuple1[1] => 1; case Tuple1[w436] => 3 })]]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = 0 match { case 0 => 2; case 1 => (Tuple1[H2[1, 7]] match { case Tuple1[v409] => ((v409 == v409) match { case true => (Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => (-1); case Tuple1[w484] => 1 }) }) }) }
  type F3[X <: Int, Y <: Int] = X
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
