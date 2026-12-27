package arfatect.gen.batch00

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0051:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a + h1model(1))) })
  def f1(x: Int, y: Int): Int = (((7 + 3) match { case 0 => { val v886: Int = 1; (-2) }; case 1 => (1 + 3); case w208 => { val v854: Int = 2; 0 } }) * (((-1) match { case 0 => 2; case 1 => 1; case w572 => 3 }) + f0(0, (-1))))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = f1(((1 / 7) * { val v878: Int = 3; (-1) }), ((3 != (-2)) match { case true => f1(2, 0); case false => y }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (A + H1[1])] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(7 + 3)] match { case Tuple1[0] => (Tuple1[1] match { case Tuple1[v886] => ((v886 == v886) match { case true => (-2) }) }); case Tuple1[1] => (1 + 3); case Tuple1[w208] => (Tuple1[2] match { case Tuple1[v854] => ((v854 == v854) match { case true => 0 }) }) }) * ((Tuple1[(-1)] match { case Tuple1[0] => 2; case Tuple1[1] => 1; case Tuple1[w572] => 3 }) + F0[H1, 0, (-1)]))
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F1[H1, (SafeDiv[1, 7] * (Tuple1[3] match { case Tuple1[v878] => ((v878 == v878) match { case true => (-1) }) })), ((3 != (-2)) match { case true => F1[H1, 2, 0]; case false => Y })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
