package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1172:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model((-2)) match { case 0 => 1; case 1 => h1model(0); case w385 => w385 })) })
  def f1(x: Int, y: Int): Int = x
  def f2(x: Int, y: Int): Int = (((0 - 0) != x) match { case true => f0({ val v646: Int = 3; 0 }, h2impl(7, 0)); case false => x })
  def f3(x: Int, y: Int): Int = ((-1) match { case 0 => y; case 1 => ((-2) match { case 0 => (2 * 2); case 1 => y; case w343 => (false match { case true => 2; case false => 3 }) }); case w877 => h1model(y) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[(-2)]] match { case Tuple1[0] => 1; case Tuple1[1] => H1[0]; case Tuple1[w385] => w385 })] }
  type F1[X <: Int, Y <: Int] = X
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((0 - 0) != X) match { case true => F0[H1, (Tuple1[3] match { case Tuple1[v646] => ((v646 == v646) match { case true => 0 }) }), H2[7, 0]]; case false => X }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(-1)] match { case Tuple1[0] => Y; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[0] => (2 * 2); case Tuple1[1] => Y; case Tuple1[w343] => (false match { case true => 2; case false => 3 }) }); case Tuple1[w877] => H1[Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-2)]
