package arfatect.gen.batch22

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2271:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), a) })
  def f1(x: Int, y: Int): Int = f0({ val v960: Int = (true match { case true => 7; case false => 0 }); (false match { case true => 7; case false => 2 }) }, (2 match { case 0 => h1model(2); case 1 => f0(1, 0); case w187 => x }))
  def f2(x: Int, y: Int): Int = ((!(0 != 0)) match { case true => y; case false => 0 })
  def f3(x: Int, y: Int): Int = { val v207: Int = (-2); v207 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), A] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[(Tuple1[(true match { case true => 7; case false => 0 })] match { case Tuple1[v960] => (false match { case true => 7; case false => 2 }) }), (Tuple1[2] match { case Tuple1[0] => H1[2]; case Tuple1[1] => F0[1, 0]; case Tuple1[w187] => X })]
  type F2[X <: Int, Y <: Int] <: Int = ![(0 != 0)] match { case true => Y; case false => 0 }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(-2)] match { case Tuple1[v207] => ((v207 == v207) match { case true => v207 }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
