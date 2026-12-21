package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1447:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(n)) })
  def f1(x: Int, y: Int): Int = (y match { case 0 => { val v941: Int = (0 match { case 0 => 7; case 1 => (-1); case w896 => 0 }); 0 }; case 1 => y; case w436 => 2 })
  def f2(x: Int, y: Int): Int = ((x <= ((-1) match { case 0 => (-1); case 1 => 0; case w114 => (-2) })) match { case true => ((0 == 2) match { case true => (-2); case false => (false match { case true => 0; case false => 0 }) }); case false => ((true match { case true => (-1); case false => (-2) }) - y) })
  def f3(x: Int, y: Int): Int = { val v169: Int = ((0 <= 7) match { case true => x; case false => (3 % 2) }); ((2 / 2) * 2) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[N]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (Tuple1[(Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => (-1); case Tuple1[w896] => 0 })] match { case Tuple1[v941] => 0 }); case Tuple1[1] => Y; case Tuple1[w436] => 2 }
  type F2[X <: Int, Y <: Int] <: Int = (X <= (Tuple1[(-1)] match { case Tuple1[0] => (-1); case Tuple1[1] => 0; case Tuple1[w114] => (-2) })) match { case true => ((0 == 2) match { case true => (-2); case false => (false match { case true => 0; case false => 0 }) }); case false => ((true match { case true => (-1); case false => (-2) }) - Y) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((0 <= 7) match { case true => X; case false => SafeMod[3, 2] })] match { case Tuple1[v169] => (SafeDiv[2, 2] * 2) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
