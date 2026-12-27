package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0224:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = ((0 <= (0 - 7)) match { case true => 7; case false => h2impl(x, (0 * 0)) })
  def f2(x: Int, y: Int): Int = (true match { case true => h2impl(y, h2impl(0, 0)); case false => ({ val v524: Int = 3; 2 } match { case 0 => ((-1) * 7); case 1 => 1; case w177 => y }) })
  def f3(x: Int, y: Int): Int = { val v986: Int = ((!true) match { case true => (0 * (-1)); case false => y }); (x - ((-2) match { case 0 => 0; case 1 => 3; case w957 => 3 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (0 <= (0 - 7)) match { case true => 7; case false => H2[X, (0 * 0)] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = true match { case true => H2[Y, H2[0, 0]]; case false => (Tuple1[(Tuple1[3] match { case Tuple1[v524] => ((v524 == v524) match { case true => 2 }) })] match { case Tuple1[0] => ((-1) * 7); case Tuple1[1] => 1; case Tuple1[w177] => Y }) }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(![true] match { case true => (0 * (-1)); case false => Y })] match { case Tuple1[v986] => (X - (Tuple1[(-2)] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w957] => 3 })) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-1)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[0, 1] =:= (-3)]
  val closedCheck2 = summon[F3[2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-1)]
