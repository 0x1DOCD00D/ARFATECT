package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2870:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a % ((-2) + 0))) })
  def f1(x: Int, y: Int): Int = { val v405: Int = f0((7 match { case 0 => 1; case 1 => 7; case w931 => 7 }), (false match { case true => 0; case false => 0 })); f0((true match { case true => 1; case false => 7 }), (2 match { case 0 => 3; case 1 => 3; case w89 => 0 })) }
  def f2(x: Int, y: Int): Int = (-2)
  def f3(x: Int, y: Int): Int = h2impl(f2({ val v554: Int = 0; 3 }, x), ((!true) match { case true => 7; case false => h2impl((-1), (-1)) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[A, ((-2) + 0)]] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[F0[(Tuple1[7] match { case Tuple1[0] => 1; case Tuple1[1] => 7; case Tuple1[w931] => 7 }), (false match { case true => 0; case false => 0 })]] match { case Tuple1[v405] => ((v405 == v405) match { case true => F0[(true match { case true => 1; case false => 7 }), (Tuple1[2] match { case Tuple1[0] => 3; case Tuple1[1] => 3; case Tuple1[w89] => 0 })] }) }
  type F2[X <: Int, Y <: Int] = (-2)
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[F2[(Tuple1[0] match { case Tuple1[v554] => ((v554 == v554) match { case true => 3 }) }), X], (![true] match { case true => 7; case false => H2[(-1), (-1)] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[(-2), H2[(-1), (-1)]]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= (-4)]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= (-4)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-4)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-4)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-4)]
