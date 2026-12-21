package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2624:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = f0(((3 == 3) match { case true => (false match { case true => 2; case false => 0 }); case false => { val v926: Int = 0; 3 } }), (-2))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (((0 match { case 0 => 7; case 1 => 1; case w447 => 1 }) - (0 - (-2))) match { case 0 => (y - 0); case 1 => { val v885: Int = { val v607: Int = 3; (-1) }; (false match { case true => 3; case false => 2 }) }; case w505 => w505 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = F0[((3 == 3) match { case true => (false match { case true => 2; case false => 0 }); case false => (Tuple1[0] match { case Tuple1[v926] => ((v926 == v926) match { case true => 3 }) }) }), (-2)]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[((Tuple1[0] match { case Tuple1[0] => 7; case Tuple1[1] => 1; case Tuple1[w447] => 1 }) - (0 - (-2)))] match { case Tuple1[0] => (Y - 0); case Tuple1[1] => (Tuple1[(Tuple1[3] match { case Tuple1[v607] => ((v607 == v607) match { case true => (-1) }) })] match { case Tuple1[v885] => (false match { case true => 3; case false => 2 }) }); case Tuple1[w505] => w505 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 5
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 5]
  val closedCheck1 = summon[F3[0, 1] =:= 5]
  val closedCheck2 = summon[F3[2, 1] =:= 5]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 5]
  val rtloCheck1 = summon[Resf3_0[0] =:= 5]
  val rtloCheck2 = summon[Resf3_0[1] =:= 5]
  val rtloCheck3 = summon[Resf3_0[4] =:= 5]
