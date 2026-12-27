package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2549:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v688: Int = 2; { val v911: Int = 0; 1 } }) })
  def f1(x: Int, y: Int): Int = (h1model({ val v178: Int = 1; 1 }) % (h2impl(7, 2) * 0))
  def f2(x: Int, y: Int): Int = (((1 != (-2)) match { case true => y; case false => h2impl(2, 3) }) match { case 0 => ((true match { case true => 3; case false => (-2) }) match { case 0 => y; case 1 => (false match { case true => 2; case false => 0 }) }); case 1 => 0; case w493 => ((false match { case true => (-2); case false => (-2) }) - f1((-2), (-1))) })
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[2] match { case Tuple1[v688] => ((v688 == v688) match { case true => (Tuple1[0] match { case Tuple1[v911] => ((v911 == v911) match { case true => 1 }) }) }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H1[(Tuple1[1] match { case Tuple1[v178] => ((v178 == v178) match { case true => 1 }) })], (H2[7, 2] * 0)]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((1 != (-2)) match { case true => Y; case false => H2[2, 3] })] match { case Tuple1[0] => ((true match { case true => 3; case false => (-2) }) match { case 0 => Y; case 1 => (false match { case true => 2; case false => 0 }) }); case Tuple1[1] => 0; case Tuple1[w493] => ((false match { case true => (-2); case false => (-2) }) - F1[H1, H2, (-2), (-1)]) }
  type F3[X <: Int, Y <: Int] = Y
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = Y
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 1]
  val closedCheck1 = summon[F3[0, 1] =:= 1]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 4]
