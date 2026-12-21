package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0375:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ({ val v485: Int = 0; 7 } + (false match { case true => 7; case false => 7 }))) })
  def f1(x: Int, y: Int): Int = 0
  def f2(x: Int, y: Int): Int = (({ val v452: Int = 3; (-2) } * { val v956: Int = 2; (-2) }) - 3)
  def f3(x: Int, y: Int): Int = f0(((false || true) match { case true => (0 - 3); case false => (3 % 7) }), 2)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), ((Tuple1[0] match { case Tuple1[v485] => ((v485 == v485) match { case true => 7 }) }) + (false match { case true => 7; case false => 7 }))] }
  type F1[X <: Int, Y <: Int] = 0
  type F2[X <: Int, Y <: Int] = (((Tuple1[3] match { case Tuple1[v452] => ((v452 == v452) match { case true => (-2) }) }) * (Tuple1[2] match { case Tuple1[v956] => ((v956 == v956) match { case true => (-2) }) })) - 3)
  type F3[X <: Int, Y <: Int] = F0[((false || true) match { case true => (0 - 3); case false => SafeMod[3, 7] }), 2]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 2]
  val closedCheck1 = summon[F3[0, 1] =:= 2]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
