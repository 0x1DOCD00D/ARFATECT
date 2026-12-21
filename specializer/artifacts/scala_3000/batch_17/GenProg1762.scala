package arfatect.gen.batch17

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1762:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((3 match { case 0 => 2; case 1 => 7; case w976 => (-1) }) % { val v779: Int = 0; 2 })) })
  def f1(x: Int, y: Int): Int = f0((0 match { case 0 => x; case 1 => y }), y)
  def f2(x: Int, y: Int): Int = f0(3, (-2))
  def f3(x: Int, y: Int): Int = (true match { case true => (1 match { case 0 => { val v795: Int = (-2); 1 }; case 1 => y; case w823 => (1 * 0) }); case false => 7 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[(Tuple1[3] match { case Tuple1[0] => 2; case Tuple1[1] => 7; case Tuple1[w976] => (-1) }), (Tuple1[0] match { case Tuple1[v779] => ((v779 == v779) match { case true => 2 }) })]] }
  type F1[X <: Int, Y <: Int] = F0[(0 match { case 0 => X; case 1 => Y }), Y]
  type F2[X <: Int, Y <: Int] = F0[3, (-2)]
  type F3[X <: Int, Y <: Int] <: Int = true match { case true => (Tuple1[1] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v795] => ((v795 == v795) match { case true => 1 }) }); case Tuple1[1] => Y; case Tuple1[w823] => (1 * 0) }); case false => 7 }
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
