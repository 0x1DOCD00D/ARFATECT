package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2222:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a match { case 0 => (0 + 2); case 1 => { val v662: Int = 1; 1 }; case w213 => a })) })
  def f1(x: Int, y: Int): Int = ((0 <= { val v79: Int = 7; 0 }) match { case true => x; case false => y })
  def f2(x: Int, y: Int): Int = (3 - ({ val v867: Int = 0; 1 } * (1 * (-2))))
  def f3(x: Int, y: Int): Int = (((false match { case true => 3; case false => 0 }) != y) match { case true => y; case false => f1(h1model((-2)), (7 * (-1))) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[A] match { case Tuple1[0] => (0 + 2); case Tuple1[1] => (Tuple1[1] match { case Tuple1[v662] => ((v662 == v662) match { case true => 1 }) }); case Tuple1[w213] => A })] }
  type F1[X <: Int, Y <: Int] <: Int = (0 <= (Tuple1[7] match { case Tuple1[v79] => ((v79 == v79) match { case true => 0 }) })) match { case true => X; case false => Y }
  type F2[X <: Int, Y <: Int] = (3 - ((Tuple1[0] match { case Tuple1[v867] => ((v867 == v867) match { case true => 1 }) }) * (1 * (-2))))
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((false match { case true => 3; case false => 0 }) != Y) match { case true => Y; case false => F1[H1[(-2)], (7 * (-1))] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (0 != Y) match { case true => Y; case false => (Tuple1[H1[(-2)]] match { case Tuple1[x_c17] => ((x_c17 == x_c17) match { case true => x_c17 }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 1]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 1]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 4]
