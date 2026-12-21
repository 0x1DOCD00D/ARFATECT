package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0587:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = { val v988: Int = (y match { case 0 => 3; case 1 => (false match { case true => 2; case false => 2 }); case w923 => f0((-1), 0) }); (y match { case 0 => (2 - 7); case 1 => v988; case w230 => y }) }
  def f2(x: Int, y: Int): Int = (y match { case 0 => x; case 1 => h1model((7 + 7)); case w206 => 0 })
  def f3(x: Int, y: Int): Int = ((y == f2(7, 7)) match { case true => ((-1) match { case 0 => h1model(1); case 1 => (2 match { case 0 => 3; case 1 => 0 }); case w698 => ((-1) match { case 0 => 0; case 1 => 7; case w531 => (-1) }) }); case false => 1 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[Y] match { case Tuple1[0] => 3; case Tuple1[1] => (false match { case true => 2; case false => 2 }); case Tuple1[w923] => F0[(-1), 0] })] match { case Tuple1[v988] => (Tuple1[Y] match { case Tuple1[0] => (2 - 7); case Tuple1[1] => v988; case Tuple1[w230] => Y }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => X; case Tuple1[1] => H1[(7 + 7)]; case Tuple1[w206] => 0 }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y == F2[H1, 7, 7]) match { case true => (Tuple1[(-1)] match { case Tuple1[0] => H1[1]; case Tuple1[1] => (2 match { case 0 => 3; case 1 => 0 }); case Tuple1[w698] => (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 7; case Tuple1[w531] => (-1) }) }); case false => 1 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y == 0) match { case true => (-1); case false => 1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
