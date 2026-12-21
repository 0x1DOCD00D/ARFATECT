package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0303:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(a)) })
  def f1(x: Int, y: Int): Int = (((true match { case true => 0; case false => 0 }) match { case 0 => 7; case 1 => (-1) }) match { case 0 => { val v738: Int = y; (-2) }; case 1 => ((false || true) match { case true => ((-1) match { case 0 => 0; case 1 => 3; case w221 => (-2) }); case false => (false match { case true => 0; case false => 3 }) }) })
  def f2(x: Int, y: Int): Int = (({ val v977: Int = 1; (-1) } < y) match { case true => 3; case false => (h2impl(1, 0) / { val v434: Int = (-2); 0 }) })
  def f3(x: Int, y: Int): Int = y

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[A]] }
  type F1[X <: Int, Y <: Int] <: Int = ((true match { case true => 0; case false => 0 }) match { case 0 => 7; case 1 => (-1) }) match { case 0 => (Tuple1[Y] match { case Tuple1[v738] => (-2) }); case 1 => ((false || true) match { case true => (Tuple1[(-1)] match { case Tuple1[0] => 0; case Tuple1[1] => 3; case Tuple1[w221] => (-2) }); case false => (false match { case true => 0; case false => 3 }) }) }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((Tuple1[1] match { case Tuple1[v977] => ((v977 == v977) match { case true => (-1) }) }) < Y) match { case true => 3; case false => SafeDiv[H2[1, 0], (Tuple1[(-2)] match { case Tuple1[v434] => ((v434 == v434) match { case true => 0 }) })] }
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
