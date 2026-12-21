package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2876:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model(0)) })
  def f1(x: Int, y: Int): Int = { val v393: Int = ((0 == 7) match { case true => h2impl((-2), 3); case false => (0 - 0) }); ((7 == 2) match { case true => { val v370: Int = 3; (-2) }; case false => y }) }
  def f2(x: Int, y: Int): Int = (((1 <= (-2)) && (false || true)) match { case true => x; case false => ((!false) match { case true => { val v927: Int = (-2); 7 }; case false => h1model(0) }) })
  def f3(x: Int, y: Int): Int = f1(y, x)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[0]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[((0 == 7) match { case true => H2[(-2), 3]; case false => (0 - 0) })] match { case Tuple1[v393] => ((7 == 2) match { case true => (Tuple1[3] match { case Tuple1[v370] => ((v370 == v370) match { case true => (-2) }) }); case false => Y }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = ((1 <= (-2)) && (false || true)) match { case true => X; case false => (![false] match { case true => (Tuple1[(-2)] match { case Tuple1[v927] => ((v927 == v927) match { case true => 7 }) }); case false => H1[0] }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[H2, Y, X]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 2
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[4] =:= 2]
