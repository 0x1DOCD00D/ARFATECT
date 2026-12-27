package arfatect.gen.batch12

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1246:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (7 match { case 0 => (1 + 3); case 1 => (2 match { case 0 => 0; case 1 => (-2); case w807 => (-1) }); case w666 => n })) })
  def f1(x: Int, y: Int): Int = ((h2impl(7, 7) * h2impl(2, (-1))) + h1model((2 % (-1))))
  def f2(x: Int, y: Int): Int = (h1model(y) match { case 0 => x; case 1 => 3; case w545 => (-1) })
  def f3(x: Int, y: Int): Int = { val v320: Int = 3; h2impl(f1(0, 0), f1((-2), 0)) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[7] match { case Tuple1[0] => (1 + 3); case Tuple1[1] => (Tuple1[2] match { case Tuple1[0] => 0; case Tuple1[1] => (-2); case Tuple1[w807] => (-1) }); case Tuple1[w666] => N })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((H2[7, 7] * H2[2, (-1)]) + H1[SafeMod[2, (-1)]])
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[Y]] match { case Tuple1[0] => X; case Tuple1[1] => 3; case Tuple1[w545] => (-1) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[v320] => ((v320 == v320) match { case true => H2[F1[H1, H2, 0, 0], F1[H1, H2, (-2), 0]] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[((H2[7, 7] * H2[2, (-1)]) + H1[0]), ((H2[7, 7] * H2[2, (-1)]) + H1[0])]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 190]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 190]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 190]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 190]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 190]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 190]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 190]
