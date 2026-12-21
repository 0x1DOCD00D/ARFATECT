package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2038:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n % 0)) })
  def f1(x: Int, y: Int): Int = (((7 == 2) || (7 <= (-2))) match { case true => ((true || true) match { case true => x; case false => (3 % 1) }); case false => { val v455: Int = h2impl(0, (-2)); (true match { case true => (-2); case false => 1 }) } })
  def f2(x: Int, y: Int): Int = ((f0(0, 1) == (3 * 3)) match { case true => 0; case false => { val v509: Int = (-2); { val v22: Int = 0; 1 } } })
  def f3(x: Int, y: Int): Int = ((0 - (0 - 3)) * { val v68: Int = (false match { case true => 0; case false => 1 }); 2 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[N, 0]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((7 == 2) || (7 <= (-2))) match { case true => ((true || true) match { case true => X; case false => SafeMod[3, 1] }); case false => (Tuple1[H2[0, (-2)]] match { case Tuple1[v455] => ((v455 == v455) match { case true => (true match { case true => (-2); case false => 1 }) }) }) }
  type F2[X <: Int, Y <: Int] <: Int = (F0[0, 1] == (3 * 3)) match { case true => 0; case false => (Tuple1[(-2)] match { case Tuple1[v509] => ((v509 == v509) match { case true => (Tuple1[0] match { case Tuple1[v22] => ((v22 == v22) match { case true => 1 }) }) }) }) }
  type F3[X <: Int, Y <: Int] = ((0 - (0 - 3)) * (Tuple1[(false match { case true => 0; case false => 1 })] match { case Tuple1[v68] => 2 }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 6
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 6]
  val closedCheck1 = summon[F3[0, 1] =:= 6]
  val closedCheck2 = summon[F3[2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[4] =:= 6]
