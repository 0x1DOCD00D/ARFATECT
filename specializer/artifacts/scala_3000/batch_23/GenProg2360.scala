package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2360:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (1 match { case 0 => y; case 1 => (h1model(0) match { case 0 => (false match { case true => 3; case false => 0 }); case 1 => (0 match { case 0 => 0; case 1 => 0; case w71 => 3 }); case w936 => h2impl(3, 3) }); case w686 => y })
  def f2(x: Int, y: Int): Int = (false match { case true => { val v500: Int = (7 * 0); (0 * 0) }; case false => (h2impl(2, 0) match { case 0 => ((-1) - (-1)); case 1 => y; case w76 => ((-2) % 0) }) })
  def f3(x: Int, y: Int): Int = 3

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[1] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[H1[0]] match { case Tuple1[0] => (false match { case true => 3; case false => 0 }); case Tuple1[1] => (Tuple1[0] match { case Tuple1[0] => 0; case Tuple1[1] => 0; case Tuple1[w71] => 3 }); case Tuple1[w936] => H2[3, 3] }); case Tuple1[w686] => Y }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = false match { case true => (Tuple1[(7 * 0)] match { case Tuple1[v500] => ((v500 == v500) match { case true => (0 * 0) }) }); case false => (Tuple1[H2[2, 0]] match { case Tuple1[0] => ((-1) - (-1)); case Tuple1[1] => Y; case Tuple1[w76] => SafeMod[(-2), 0] }) }
  type F3[X <: Int, Y <: Int] = 3
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
