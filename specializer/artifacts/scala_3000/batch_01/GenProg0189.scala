package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0189:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (false match { case true => (7 / 3); case false => a })) })
  def f1(x: Int, y: Int): Int = (0 match { case 0 => (h1model(3) match { case 0 => x; case 1 => (-2); case w129 => (false match { case true => 2; case false => 0 }) }); case 1 => (x * y); case w214 => 1 })
  def f2(x: Int, y: Int): Int = (-1)
  def f3(x: Int, y: Int): Int = (((3 % (-2)) == f1(3, 1)) match { case true => (h2impl(0, 7) * y); case false => (true match { case true => y; case false => 3 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (false match { case true => SafeDiv[7, 3]; case false => A })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => (Tuple1[H1[3]] match { case Tuple1[0] => X; case Tuple1[1] => (-2); case Tuple1[w129] => (false match { case true => 2; case false => 0 }) }); case Tuple1[1] => (X * Y); case Tuple1[w214] => 1 }
  type F2[X <: Int, Y <: Int] = (-1)
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (SafeMod[3, (-2)] == F1[H1, 3, 1]) match { case true => (H2[0, 7] * Y); case false => (true match { case true => Y; case false => 3 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = (1 == (Tuple1[H1[3]] match { case Tuple1[0] => 3; case Tuple1[1] => (-2); case Tuple1[w129_1] => 0 })) match { case true => (H2[0, 7] * Y); case false => Y }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 4]
