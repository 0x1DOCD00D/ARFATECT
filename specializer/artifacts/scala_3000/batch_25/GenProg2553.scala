package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2553:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 / 0) - (1 match { case 0 => 2; case 1 => 0; case w543 => 3 }))) })
  def f1(x: Int, y: Int): Int = (((0 < (-2)) match { case true => (3 % (-2)); case false => (false match { case true => 3; case false => 0 }) }) * { val v763: Int = 7; ((-1) % 3) })
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = ((true match { case true => f1(1, 1); case false => { val v62: Int = (-2); 0 } }) / h1model(y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeDiv[2, 0] - (Tuple1[1] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w543] => 3 }))] }
  type F1[X <: Int, Y <: Int] = (((0 < (-2)) match { case true => SafeMod[3, (-2)]; case false => (false match { case true => 3; case false => 0 }) }) * (Tuple1[7] match { case Tuple1[v763] => ((v763 == v763) match { case true => SafeMod[(-1), 3] }) }))
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[(true match { case true => F1[1, 1]; case false => (Tuple1[(-2)] match { case Tuple1[v62] => ((v62 == v62) match { case true => 0 }) }) }), H1[Y]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[0, H1[Y]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
