package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0005:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = (false match { case true => 0; case false => x })
  def f2(x: Int, y: Int): Int = ((y <= ((-1) + 0)) match { case true => 1; case false => f0((false match { case true => 7; case false => (-2) }), (true match { case true => 1; case false => 3 })) })
  def f3(x: Int, y: Int): Int = ((2 match { case 0 => f0((-1), 0); case 1 => (7 * (-2)); case w112 => h1model(1) }) % y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = false match { case true => 0; case false => X }
  type F2[X <: Int, Y <: Int] <: Int = (Y <= ((-1) + 0)) match { case true => 1; case false => F0[(false match { case true => 7; case false => (-2) }), (true match { case true => 1; case false => 3 })] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(Tuple1[2] match { case Tuple1[0] => F0[(-1), 0]; case Tuple1[1] => (7 * (-2)); case Tuple1[w112] => H1[1] }), Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[H1[1], Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-2)]
