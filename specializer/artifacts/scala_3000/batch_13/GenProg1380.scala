package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1380:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((7 - 3))) })
  def f1(x: Int, y: Int): Int = (h1model(x) - (false match { case true => h1model(3); case false => (0 % 7) }))
  def f2(x: Int, y: Int): Int = ((x == (-1)) match { case true => (-2); case false => ({ val v712: Int = 2; 2 } / (0 + (-1))) })
  def f3(x: Int, y: Int): Int = { val v201: Int = x; { val v155: Int = (2 % (-1)); x } }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(7 - 3)]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (H1[X] - (false match { case true => H1[3]; case false => SafeMod[0, 7] }))
  type F2[X <: Int, Y <: Int] <: Int = (X == (-1)) match { case true => (-2); case false => SafeDiv[(Tuple1[2] match { case Tuple1[v712] => ((v712 == v712) match { case true => 2 }) }), (0 + (-1))] }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[v201] => (Tuple1[SafeMod[2, (-1)]] match { case Tuple1[v155] => ((v155 == v155) match { case true => X }) }) }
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
