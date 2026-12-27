package arfatect.gen.batch19

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1991:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model((-2)) - (-2))) })
  def f1(x: Int, y: Int): Int = h1model(((!true) match { case true => (true match { case true => 0; case false => 0 }); case false => (-1) }))
  def f2(x: Int, y: Int): Int = h1model(x)
  def f3(x: Int, y: Int): Int = (((false match { case true => 7; case false => 7 }) + (true match { case true => (-2); case false => 1 })) match { case 0 => x; case 1 => f1(3, { val v775: Int = 0; 0 }); case w235 => 1 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (H1[(-2)] - (-2))] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(![true] match { case true => (true match { case true => 0; case false => 0 }); case false => (-1) })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[X]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((false match { case true => 7; case false => 7 }) + (true match { case true => (-2); case false => 1 }))] match { case Tuple1[0] => X; case Tuple1[1] => F1[H1, 3, (Tuple1[0] match { case Tuple1[v775] => ((v775 == v775) match { case true => 0 }) })]; case Tuple1[w235] => 1 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
