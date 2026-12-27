package arfatect.gen.batch16

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1603:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = { val v548: Int = ((1 match { case 0 => 0; case 1 => (-1); case w268 => (-1) }) match { case 0 => (0 % (-1)); case 1 => (-1); case w861 => { val v333: Int = 1; (-2) } }); (((-1) - 1) / (-1)) }
  def f3(x: Int, y: Int): Int = f2(f1((2 match { case 0 => 1; case 1 => (-2); case w741 => 0 }), ((-2) * 2)), h1model(y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Tuple1[(Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => (-1); case Tuple1[w268] => (-1) })] match { case Tuple1[0] => SafeMod[0, (-1)]; case Tuple1[1] => (-1); case Tuple1[w861] => (Tuple1[1] match { case Tuple1[v333] => ((v333 == v333) match { case true => (-2) }) }) })] match { case Tuple1[v548] => SafeDiv[((-1) - 1), (-1)] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F2[F1[(Tuple1[2] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w741] => 0 }), ((-2) * 2)], H1[Y]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[Y]] match { case Tuple1[y_1] => ((y_1 == y_1) match { case true => 2 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 2]
