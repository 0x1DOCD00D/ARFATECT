package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0709:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (n * h1model(7))) })
  def f1(x: Int, y: Int): Int = (((!true) match { case true => { val v822: Int = (-2); 1 }; case false => (2 - 3) }) match { case 0 => ((1 < 3) match { case true => (3 + 3); case false => (7 - 7) }); case 1 => ({ val v649: Int = 3; 7 } match { case 0 => 1; case 1 => f0((-2), 3); case w394 => (0 - 0) }); case w997 => (-1) })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = h1model(((0 / 3) / f2(0, 1)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (N * H1[7])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(![true] match { case true => (Tuple1[(-2)] match { case Tuple1[v822] => ((v822 == v822) match { case true => 1 }) }); case false => (2 - 3) })] match { case Tuple1[0] => ((1 < 3) match { case true => (3 + 3); case false => (7 - 7) }); case Tuple1[1] => (Tuple1[(Tuple1[3] match { case Tuple1[v649] => ((v649 == v649) match { case true => 7 }) })] match { case Tuple1[0] => 1; case Tuple1[1] => F0[H1, (-2), 3]; case Tuple1[w394] => (0 - 0) }); case Tuple1[w997] => (-1) }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[SafeDiv[SafeDiv[0, 3], F2[0, 1]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[0]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-3)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-3)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-3)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-3)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-3)]
