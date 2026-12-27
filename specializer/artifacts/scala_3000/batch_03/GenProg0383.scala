package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0383:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((!true) match { case true => h1model(1); case false => (0 match { case 0 => 7; case 1 => 2; case w318 => 0 }) })) })
  def f1(x: Int, y: Int): Int = (((false match { case true => 0; case false => 3 }) - (2 match { case 0 => 7; case 1 => 7 })) % 1)
  def f2(x: Int, y: Int): Int = ((!((-1) <= 0)) match { case true => f1((true match { case true => (-2); case false => 0 }), 3); case false => ((3 % 0) / 1) })
  def f3(x: Int, y: Int): Int = (((!true) && ((-1) < 7)) match { case true => ((7 - 1) * (3 * 7)); case false => h2impl(x, { val v841: Int = 1; 7 }) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (![true] match { case true => H1[1]; case false => (Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 2; case Tuple1[w318] => 0 }) })] }
  type F1[X <: Int, Y <: Int] = SafeMod[((false match { case true => 0; case false => 3 }) - (2 match { case 0 => 7; case 1 => 7 })), 1]
  type F2[X <: Int, Y <: Int] <: Int = ![((-1) <= 0)] match { case true => F1[(true match { case true => (-2); case false => 0 }), 3]; case false => SafeDiv[SafeMod[3, 0], 1] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (![true] && ((-1) < 7)) match { case true => ((7 - 1) * (3 * 7)); case false => H2[X, (Tuple1[1] match { case Tuple1[v841] => ((v841 == v841) match { case true => 7 }) })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, 7]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-10)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-7)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
