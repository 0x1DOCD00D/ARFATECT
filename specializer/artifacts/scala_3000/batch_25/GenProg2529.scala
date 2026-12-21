package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2529:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v887: Int = h1model(0); (true match { case true => 1; case false => (-2) }) }) })
  def f1(x: Int, y: Int): Int = (((2 < 7) match { case true => h1model((-2)); case false => x }) / h1model((2 % 3)))
  def f2(x: Int, y: Int): Int = h2impl((y * (2 - (-2))), (y * (true match { case true => 0; case false => 0 })))
  def f3(x: Int, y: Int): Int = f0({ val v684: Int = 7; (2 match { case 0 => 7; case 1 => (-2); case w594 => 0 }) }, ((-2) + f2(3, 2)))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[0]] match { case Tuple1[v887] => ((v887 == v887) match { case true => (true match { case true => 1; case false => (-2) }) }) })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[((2 < 7) match { case true => H1[(-2)]; case false => X }), H1[SafeMod[2, 3]]]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[(Y * (2 - (-2))), (Y * (true match { case true => 0; case false => 0 }))]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, (Tuple1[7] match { case Tuple1[v684] => ((v684 == v684) match { case true => (Tuple1[2] match { case Tuple1[0] => 7; case Tuple1[1] => (-2); case Tuple1[w594] => 0 }) }) }), ((-2) + F2[H2, 3, 2])]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[((-2) + H2[8, 0])] match { case Tuple1[a_1] => ((a_1 == a_1) match { case true => a_1 }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 22]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 22]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 22]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 22]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 22]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 22]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 22]
