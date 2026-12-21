package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1308:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v87: Int = h1model(0); (-1) }) })
  def f1(x: Int, y: Int): Int = (f0(f0(3, 1), x) match { case 0 => { val v882: Int = (false match { case true => 0; case false => 1 }); y }; case 1 => ((!true) match { case true => 3; case false => x }); case w382 => x })
  def f2(x: Int, y: Int): Int = (y % ((0 % 1) / y))
  def f3(x: Int, y: Int): Int = (x / x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[0]] match { case Tuple1[v87] => ((v87 == v87) match { case true => (-1) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F0[H1, F0[H1, 3, 1], X]] match { case Tuple1[0] => (Tuple1[(false match { case true => 0; case false => 1 })] match { case Tuple1[v882] => Y }); case Tuple1[1] => (![true] match { case true => 3; case false => X }); case Tuple1[w382] => X }
  type F2[X <: Int, Y <: Int] = SafeMod[Y, SafeDiv[SafeMod[0, 1], Y]]
  type F3[X <: Int, Y <: Int] = SafeDiv[X, X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
