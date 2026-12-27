package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2675:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v487: Int = n; a }) })
  def f1(x: Int, y: Int): Int = { val v423: Int = 1; x }
  def f2(x: Int, y: Int): Int = ((((-2) + (-2)) == ((-2) / 0)) match { case true => { val v108: Int = ((-1) * 7); h1model(1) }; case false => 0 })
  def f3(x: Int, y: Int): Int = (x * ({ val v904: Int = 7; 0 } + y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[N] match { case Tuple1[v487] => A })] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[v423] => ((v423 == v423) match { case true => X }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (((-2) + (-2)) == SafeDiv[(-2), 0]) match { case true => (Tuple1[((-1) * 7)] match { case Tuple1[v108] => ((v108 == v108) match { case true => H1[1] }) }); case false => 0 }
  type F3[X <: Int, Y <: Int] = (X * ((Tuple1[7] match { case Tuple1[v904] => ((v904 == v904) match { case true => 0 }) }) + Y))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (2 * (0 + Y))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 8]
