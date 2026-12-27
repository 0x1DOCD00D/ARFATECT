package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2138:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h2impl((-2), 3) - n)) })
  def f1(x: Int, y: Int): Int = f0(((false match { case true => (-2); case false => (-1) }) % { val v688: Int = (-1); 0 }), f0((false match { case true => 0; case false => (-1) }), (true match { case true => 7; case false => (-1) })))
  def f2(x: Int, y: Int): Int = (((2 < (-2)) && (0 < 3)) match { case true => 3; case false => h1model((0 + 0)) })
  def f3(x: Int, y: Int): Int = ((y <= 0) match { case true => x; case false => x })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), (H2[(-2), 3] - N)] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H2, SafeMod[(false match { case true => (-2); case false => (-1) }), (Tuple1[(-1)] match { case Tuple1[v688] => ((v688 == v688) match { case true => 0 }) })], F0[H2, (false match { case true => 0; case false => (-1) }), (true match { case true => 7; case false => (-1) })]]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((2 < (-2)) && (0 < 3)) match { case true => 3; case false => H1[(0 + 0)] }
  type F3[X <: Int, Y <: Int] <: Int = (Y <= 0) match { case true => X; case false => X }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = (Y <= 0) match { case true => 2; case false => 2 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
