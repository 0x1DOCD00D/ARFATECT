package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1744:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) - 0) + ((-2) match { case 0 => 0; case 1 => 1; case w934 => (-1) }))) })
  def f1(x: Int, y: Int): Int = f0(y, (true match { case true => (2 match { case 0 => 0; case 1 => 3; case w943 => 2 }); case false => h2impl(3, (-1)) }))
  def f2(x: Int, y: Int): Int = (x - ((1 != 2) match { case true => 0; case false => y }))
  def f3(x: Int, y: Int): Int = ((1 <= (0 match { case 0 => 0; case 1 => 7; case w154 => 0 })) match { case true => 0; case false => ((false match { case true => 3; case false => 3 }) match { case 0 => h1model(0); case 1 => (1 - 0); case w749 => 0 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) - 0) + (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w934] => (-1) }))] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[Y, (true match { case true => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w943] => 2 }); case false => H2[3, (-1)] })]
  type F2[X <: Int, Y <: Int] = (X - ((1 != 2) match { case true => 0; case false => Y }))
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (1 <= (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w154] => 0 })) match { case true => 0; case false => (Tuple1[(false match { case true => 3; case false => 3 })] match { case Tuple1[0] => H1[0]; case Tuple1[1] => (1 - 0); case Tuple1[w749] => 0 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
