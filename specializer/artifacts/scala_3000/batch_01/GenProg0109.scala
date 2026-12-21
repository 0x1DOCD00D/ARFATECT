package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0109:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = ((y + y) + { val v758: Int = y; 0 })
  def f2(x: Int, y: Int): Int = (f1(((-1) - 1), ((-2) - 0)) % ({ val v648: Int = 3; 0 } match { case 0 => y; case 1 => f0(3, 2); case w53 => h2impl(3, 2) }))
  def f3(x: Int, y: Int): Int = (3 match { case 0 => ((2 + 7) match { case 0 => { val v505: Int = 0; 7 }; case 1 => x; case w703 => f1(7, (-2)) }); case 1 => 1; case w494 => f1(f2(0, 1), h2impl(3, 0)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] = ((Y + Y) + (Tuple1[Y] match { case Tuple1[v758] => 0 }))
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[F1[((-1) - 1), ((-2) - 0)], (Tuple1[(Tuple1[3] match { case Tuple1[v648] => ((v648 == v648) match { case true => 0 }) })] match { case Tuple1[0] => Y; case Tuple1[1] => F0[3, 2]; case Tuple1[w53] => H2[3, 2] })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[0] => (Tuple1[(2 + 7)] match { case Tuple1[0] => (Tuple1[0] match { case Tuple1[v505] => ((v505 == v505) match { case true => 7 }) }); case Tuple1[1] => X; case Tuple1[w703] => F1[7, (-2)] }); case Tuple1[1] => 1; case Tuple1[w494] => F1[F2[H2, 0, 1], H2[3, 0]] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H2[3, 0]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => ((y_1 + y_1) + 0) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 18]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 18]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 18]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 18]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 18]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 18]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 18]
