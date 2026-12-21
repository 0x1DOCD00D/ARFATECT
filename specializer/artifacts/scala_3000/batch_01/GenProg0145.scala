package arfatect.gen.batch01

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0145:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = (0 / ((0 != (-2)) match { case true => 2; case false => x }))
  def f2(x: Int, y: Int): Int = ((2 <= 7) match { case true => (h1model(3) match { case 0 => 1; case 1 => f0((-1), (-2)); case w10 => (-2) }); case false => f0((7 match { case 0 => 3; case 1 => 1; case w705 => 1 }), ((-2) / 2)) })
  def f3(x: Int, y: Int): Int = { val v754: Int = 3; (v754 match { case 0 => (false match { case true => (-1); case false => 7 }); case 1 => h2impl((-1), 0); case w959 => 0 }) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = SafeDiv[0, ((0 != (-2)) match { case true => 2; case false => X })]
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (2 <= 7) match { case true => (Tuple1[H1[3]] match { case Tuple1[0] => 1; case Tuple1[1] => F0[(-1), (-2)]; case Tuple1[w10] => (-2) }); case false => F0[(Tuple1[7] match { case Tuple1[0] => 3; case Tuple1[1] => 1; case Tuple1[w705] => 1 }), SafeDiv[(-2), 2]] }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[3] match { case Tuple1[v754] => ((v754 == v754) match { case true => (Tuple1[v754] match { case Tuple1[0] => (false match { case true => (-1); case false => 7 }); case Tuple1[1] => H2[(-1), 0]; case Tuple1[w959] => 0 }) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
