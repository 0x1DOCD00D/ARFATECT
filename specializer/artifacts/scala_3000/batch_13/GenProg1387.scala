package arfatect.gen.batch13

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1387:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v617: Int = { val v58: Int = 0; 0 }; 2 }) })
  def f1(x: Int, y: Int): Int = (-2)
  def f2(x: Int, y: Int): Int = (((0 * 0) - (2 % 2)) match { case 0 => x; case 1 => f0({ val v361: Int = 0; 3 }, (2 % 7)); case w398 => (y % { val v127: Int = 2; 3 }) })
  def f3(x: Int, y: Int): Int = h2impl(x, ((!true) match { case true => 0; case false => h2impl(0, (-2)) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(Tuple1[0] match { case Tuple1[v58] => ((v58 == v58) match { case true => 0 }) })] match { case Tuple1[v617] => 2 })] }
  type F1[X <: Int, Y <: Int] = (-2)
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[((0 * 0) - SafeMod[2, 2])] match { case Tuple1[0] => X; case Tuple1[1] => F0[(Tuple1[0] match { case Tuple1[v361] => ((v361 == v361) match { case true => 3 }) }), SafeMod[2, 7]]; case Tuple1[w398] => SafeMod[Y, (Tuple1[2] match { case Tuple1[v127] => ((v127 == v127) match { case true => 3 }) })] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[X, (![true] match { case true => 0; case false => H2[0, (-2)] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, H2[0, (-2)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-5)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 4]
