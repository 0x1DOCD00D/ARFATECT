package arfatect.gen.batch23

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2336:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 % 1) - (1 / 3))) })
  def f1(x: Int, y: Int): Int = f0(({ val v340: Int = 0; 1 } - (0 + 3)), y)
  def f2(x: Int, y: Int): Int = (x / ((0 <= 1) match { case true => { val v806: Int = 7; 1 }; case false => (-1) }))
  def f3(x: Int, y: Int): Int = (h1model((-2)) match { case 0 => h2impl(((-1) % 3), (7 % 3)); case 1 => f2(f1(7, 3), f0(2, 1)); case w716 => w716 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (SafeMod[2, 1] - SafeDiv[1, 3])] }
  type F1[X <: Int, Y <: Int] = F0[((Tuple1[0] match { case Tuple1[v340] => ((v340 == v340) match { case true => 1 }) }) - (0 + 3)), Y]
  type F2[X <: Int, Y <: Int] = SafeDiv[X, ((0 <= 1) match { case true => (Tuple1[7] match { case Tuple1[v806] => ((v806 == v806) match { case true => 1 }) }); case false => (-1) })]
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[H1[(-2)]] match { case Tuple1[0] => H2[SafeMod[(-1), 3], SafeMod[7, 3]]; case Tuple1[1] => F2[F1[7, 3], F0[2, 1]]; case Tuple1[w716] => w716 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[(-2)]] match { case Tuple1[0] => H2[(-1), 1]; case Tuple1[1] => SafeDiv[3, 1]; case Tuple1[w716_1] => w716_1 }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= 3]
