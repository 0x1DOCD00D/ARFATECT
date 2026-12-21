package arfatect.gen.batch20

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2005:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v522: Int = (-1); 3 } match { case 0 => 1; case 1 => (1 / 3); case w411 => (3 / (-1)) })) })
  def f1(x: Int, y: Int): Int = (x match { case 0 => h2impl(y, ((-1) % 3)); case 1 => ((1 / 0) match { case 0 => (7 % (-1)); case 1 => 3 }); case w516 => h1model((1 * 0)) })
  def f2(x: Int, y: Int): Int = (0 % (h1model(3) % { val v886: Int = 0; 0 }))
  def f3(x: Int, y: Int): Int = 7

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[(-1)] match { case Tuple1[v522] => ((v522 == v522) match { case true => 3 }) })] match { case Tuple1[0] => 1; case Tuple1[1] => SafeDiv[1, 3]; case Tuple1[w411] => SafeDiv[3, (-1)] })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[X] match { case Tuple1[0] => H2[Y, SafeMod[(-1), 3]]; case Tuple1[1] => (SafeDiv[1, 0] match { case 0 => SafeMod[7, (-1)]; case 1 => 3 }); case Tuple1[w516] => H1[(1 * 0)] }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[0, SafeMod[H1[3], (Tuple1[0] match { case Tuple1[v886] => ((v886 == v886) match { case true => 0 }) })]]
  type F3[X <: Int, Y <: Int] = 7
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 7
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 7]
  val closedCheck1 = summon[F3[0, 1] =:= 7]
  val closedCheck2 = summon[F3[2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 7]
  val rtloCheck1 = summon[Resf3_0[0] =:= 7]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 7]
