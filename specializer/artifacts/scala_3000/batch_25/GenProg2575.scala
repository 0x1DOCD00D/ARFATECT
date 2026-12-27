package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2575:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model((-1)) * a)) })
  def f1(x: Int, y: Int): Int = h1model(((0 + (-1)) % y))
  def f2(x: Int, y: Int): Int = (((3 < (-1)) match { case true => f1((-1), 0); case false => 2 }) match { case 0 => f1((3 - 1), { val v145: Int = 2; 2 }); case 1 => (h1model(0) match { case 0 => (7 % 0); case 1 => x; case w962 => (7 match { case 0 => (-1); case 1 => 2 }) }); case w355 => x })
  def f3(x: Int, y: Int): Int = h2impl(7, (1 % x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[(-1)] * A)] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[SafeMod[(0 + (-1)), Y]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((3 < (-1)) match { case true => F1[H1, (-1), 0]; case false => 2 })] match { case Tuple1[0] => F1[H1, (3 - 1), (Tuple1[2] match { case Tuple1[v145] => ((v145 == v145) match { case true => 2 }) })]; case Tuple1[1] => (Tuple1[H1[0]] match { case Tuple1[0] => SafeMod[7, 0]; case Tuple1[1] => X; case Tuple1[w962] => (7 match { case 0 => (-1); case 1 => 2 }) }); case Tuple1[w355] => X }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[7, SafeMod[1, X]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[7, 1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 21]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 20]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 20]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 20]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 20]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 20]
