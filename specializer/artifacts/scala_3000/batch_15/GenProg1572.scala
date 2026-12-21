package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1572:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((false match { case true => 1; case false => 0 }), (3 % 3))) })
  def f1(x: Int, y: Int): Int = f0(((7 < 7) match { case true => (-2); case false => f0(3, 0) }), h2impl((1 + 0), 3))
  def f2(x: Int, y: Int): Int = 0
  def f3(x: Int, y: Int): Int = ((y == (-2)) match { case true => (1 match { case 0 => (true match { case true => 3; case false => 2 }); case 1 => (3 * 3) }); case false => (y match { case 0 => (false match { case true => 1; case false => 3 }); case 1 => ((-2) - (-2)); case w475 => (7 / 7) }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(false match { case true => 1; case false => 0 }), SafeMod[3, 3]]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, ((7 < 7) match { case true => (-2); case false => F0[H2, 3, 0] }), H2[(1 + 0), 3]]
  type F2[X <: Int, Y <: Int] = 0
  type F3[X <: Int, Y <: Int] <: Int = (Y == (-2)) match { case true => (1 match { case 0 => (true match { case true => 3; case false => 2 }); case 1 => (3 * 3) }); case false => (Tuple1[Y] match { case Tuple1[0] => (false match { case true => 1; case false => 3 }); case Tuple1[1] => ((-2) - (-2)); case Tuple1[w475] => SafeDiv[7, 7] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y == (-2)) match { case true => 9; case false => (Tuple1[Y] match { case Tuple1[0] => 3; case Tuple1[1] => 0; case Tuple1[w475_1] => 1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 9]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
