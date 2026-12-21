package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2983:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 == (-2)) match { case true => h1model(1); case false => a })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = f1(y, { val v270: Int = (0 match { case 0 => 2; case 1 => 1; case w590 => 0 }); v270 })
  def f3(x: Int, y: Int): Int = ((!((-1) != 7)) match { case true => y; case false => f2((1 match { case 0 => 2; case 1 => (-2); case w273 => 3 }), 7) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((1 == (-2)) match { case true => H1[1]; case false => A })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[X <: Int, Y <: Int] = F1[Y, (Tuple1[(Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w590] => 0 })] match { case Tuple1[v270] => v270 })]
  type F3[X <: Int, Y <: Int] <: Int = ![((-1) != 7)] match { case true => Y; case false => F2[(Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => (-2); case Tuple1[w273] => 3 }), 7] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
