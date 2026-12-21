package arfatect.gen.batch06

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0621:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl({ val v813: Int = (-2); 0 }, a)) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = f0(y, (((-2) == 2) match { case true => (1 * 3); case false => { val v307: Int = 0; 7 } }))
  def f3(x: Int, y: Int): Int = ((f1(2, 0) < 7) match { case true => (y match { case 0 => (-1); case 1 => f2(7, (-2)); case w937 => (3 % 7) }); case false => (y / y) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(Tuple1[(-2)] match { case Tuple1[v813] => ((v813 == v813) match { case true => 0 }) }), A]] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, Y, (((-2) == 2) match { case true => (1 * 3); case false => (Tuple1[0] match { case Tuple1[v307] => ((v307 == v307) match { case true => 7 }) }) })]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F1[2, 0] < 7) match { case true => (Tuple1[Y] match { case Tuple1[0] => (-1); case Tuple1[1] => F2[H2, 7, (-2)]; case Tuple1[w937] => SafeMod[3, 7] }); case false => SafeDiv[Y, Y] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w937_1] => 3 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 7]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 7]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 7]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[1] =:= 7]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
