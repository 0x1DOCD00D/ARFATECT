package arfatect.gen.batch07

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0705:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 0) })
  def f1(x: Int, y: Int): Int = { val v341: Int = ((-1) / f0((-1), (-1))); { val v295: Int = ((-1) * (-1)); x } }
  def f2(x: Int, y: Int): Int = ((-2) % h1model((-2)))
  def f3(x: Int, y: Int): Int = h2impl((((-2) != 7) match { case true => h2impl(0, 3); case false => { val v810: Int = 3; 0 } }), ((false match { case true => (-1); case false => 1 }) match { case 0 => x; case 1 => 1; case w38 => f2(3, 3) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 0] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(-1), F0[(-1), (-1)]]] match { case Tuple1[v341] => ((v341 == v341) match { case true => (Tuple1[((-1) * (-1))] match { case Tuple1[v295] => ((v295 == v295) match { case true => X }) }) }) }
  type F2[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[(-2), H1[(-2)]]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(((-2) != 7) match { case true => H2[0, 3]; case false => (Tuple1[3] match { case Tuple1[v810] => ((v810 == v810) match { case true => 0 }) }) }), (Tuple1[(false match { case true => (-1); case false => 1 })] match { case Tuple1[0] => X; case Tuple1[1] => 1; case Tuple1[w38] => F2[H1, 3, 3] })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[H2[0, 3], 1]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-10)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-10)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-10)]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-10)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= (-10)]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= (-10)]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-10)]
