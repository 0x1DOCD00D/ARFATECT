package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1453:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 != 1) match { case true => (1 match { case 0 => 0; case 1 => 0; case w842 => 0 }); case false => h1model(2) })) })
  def f1(x: Int, y: Int): Int = ((-2) match { case 0 => (x - (false match { case true => (-2); case false => (-2) })); case 1 => ((0 match { case 0 => 7; case 1 => 7 }) * (-1)) })
  def f2(x: Int, y: Int): Int = h2impl((y * (0 / 7)), y)
  def f3(x: Int, y: Int): Int = (({ val v481: Int = (-1); (-2) } < 1) match { case true => (y match { case 0 => 3; case 1 => (7 match { case 0 => 0; case 1 => 0; case w212 => 3 }) }); case false => { val v519: Int = 1; h2impl((-1), 1) } })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((3 != 1) match { case true => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w842] => 0 }); case false => H1[2] })] }
  type F1[X <: Int, Y <: Int] <: Int = (-2) match { case 0 => (X - (false match { case true => (-2); case false => (-2) })); case 1 => ((0 match { case 0 => 7; case 1 => 7 }) * (-1)) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Y * SafeDiv[0, 7]), Y]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[(-1)] match { case Tuple1[v481] => ((v481 == v481) match { case true => (-2) }) }) < 1) match { case true => (Y match { case 0 => 3; case 1 => (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w212] => 3 }) }); case false => (Tuple1[1] match { case Tuple1[v519] => ((v519 == v519) match { case true => H2[(-1), 1] }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Y match { case 0 => 3; case 1 => 3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
