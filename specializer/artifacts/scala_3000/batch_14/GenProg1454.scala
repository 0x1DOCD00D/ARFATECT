package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1454:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = (((true match { case true => 2; case false => 2 }) < { val v618: Int = (-1); 2 }) match { case true => 1; case false => 1 })
  def f2(x: Int, y: Int): Int = f1(({ val v765: Int = 1; 2 } * 3), y)
  def f3(x: Int, y: Int): Int = ((0 < (2 - (-1))) match { case true => ({ val v195: Int = 7; 1 } % h1model((-2))); case false => h2impl(y, (0 * (-1))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] <: Int = ((true match { case true => 2; case false => 2 }) < (Tuple1[(-1)] match { case Tuple1[v618] => ((v618 == v618) match { case true => 2 }) })) match { case true => 1; case false => 1 }
  type F2[X <: Int, Y <: Int] = F1[((Tuple1[1] match { case Tuple1[v765] => ((v765 == v765) match { case true => 2 }) }) * 3), Y]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (0 < (2 - (-1))) match { case true => SafeMod[(Tuple1[7] match { case Tuple1[v195] => ((v195 == v195) match { case true => 1 }) }), H1[(-2)]]; case false => H2[Y, (0 * (-1))] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeMod[1, H1[(-2)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 0]
