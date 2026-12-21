package arfatect.gen.batch15

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1525:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (((-1) - 2) * (false match { case true => 7; case false => 1 }))) })
  def f1(x: Int, y: Int): Int = { val v228: Int = (1 match { case 0 => (true match { case true => 3; case false => 2 }); case 1 => y; case w405 => f0((-2), 1) }); 0 }
  def f2(x: Int, y: Int): Int = x
  def f3(x: Int, y: Int): Int = { val v914: Int = { val v704: Int = h2impl(1, 7); y }; 3 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (((-1) - 2) * (false match { case true => 7; case false => 1 }))] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[1] match { case Tuple1[0] => (true match { case true => 3; case false => 2 }); case Tuple1[1] => Y; case Tuple1[w405] => F0[(-2), 1] })] match { case Tuple1[v228] => 0 }
  type F2[X <: Int, Y <: Int] = X
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[1, 7]] match { case Tuple1[v704] => ((v704 == v704) match { case true => Y }) })] match { case Tuple1[v914] => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[H2[1, 7]] match { case Tuple1[v704_1] => ((v704_1 == v704_1) match { case true => Y }) })] match { case Tuple1[v914_2] => 3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 3]
