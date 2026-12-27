package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1463:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((-1) + h1model(1))) })
  def f1(x: Int, y: Int): Int = (((0 <= 0) match { case true => (false match { case true => 0; case false => 2 }); case false => f0(3, 0) }) match { case 0 => ((0 / 0) match { case 0 => (0 / 2); case 1 => (1 * (-2)); case w216 => y }); case 1 => ({ val v78: Int = 0; (-2) } % h2impl(3, 0)); case w461 => ((3 - 7) + 7) })
  def f2(x: Int, y: Int): Int = (((false match { case true => 0; case false => 3 }) - f1((-2), 0)) % 0)
  def f3(x: Int, y: Int): Int = h2impl(0, 2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((-1) + H1[1])] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 <= 0) match { case true => (false match { case true => 0; case false => 2 }); case false => F0[H1, 3, 0] })] match { case Tuple1[0] => (Tuple1[SafeDiv[0, 0]] match { case Tuple1[0] => SafeDiv[0, 2]; case Tuple1[1] => (1 * (-2)); case Tuple1[w216] => Y }); case Tuple1[1] => SafeMod[(Tuple1[0] match { case Tuple1[v78] => ((v78 == v78) match { case true => (-2) }) }), H2[3, 0]]; case Tuple1[w461] => ((3 - 7) + 7) }
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[((false match { case true => 0; case false => 3 }) - F1[H1, H2, (-2), 0]), 0]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[0, 2]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[0, 2]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-2)]
