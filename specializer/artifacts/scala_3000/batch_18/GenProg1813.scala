package arfatect.gen.batch18

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1813:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = { val v701: Int = (((-1) % (-2)) - 3); (f0((-1), (-1)) % (0 match { case 0 => 2; case 1 => 1 })) }
  def f2(x: Int, y: Int): Int = (true match { case true => (-1); case false => (7 % f1(0, 7)) })
  def f3(x: Int, y: Int): Int = (({ val v881: Int = 3; 7 } * ((-1) - 0)) / f0(h1model(3), f1((-2), (-1))))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] <: Int = Tuple1[(SafeMod[(-1), (-2)] - 3)] match { case Tuple1[v701] => ((v701 == v701) match { case true => SafeMod[F0[(-1), (-1)], (0 match { case 0 => 2; case 1 => 1 })] }) }
  type F2[X <: Int, Y <: Int] <: Int = true match { case true => (-1); case false => SafeMod[7, F1[0, 7]] }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[((Tuple1[3] match { case Tuple1[v881] => ((v881 == v881) match { case true => 7 }) }) * ((-1) - 0)), F0[H1[3], F1[(-2), (-1)]]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = SafeDiv[(-7), (Tuple1[H1[3]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => (-1); case false => Resf0_0[(n_1 - 1), n_1] }) }) })]
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), N] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= (-7)]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= (-7)]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= (-7)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-7)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-7)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-7)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-7)]
