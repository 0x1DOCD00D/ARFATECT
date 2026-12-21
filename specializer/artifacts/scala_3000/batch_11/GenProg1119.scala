package arfatect.gen.batch11

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1119:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (3 % n)) })
  def f1(x: Int, y: Int): Int = f0(({ val v347: Int = (-2); 2 } / x), 3)
  def f2(x: Int, y: Int): Int = ((f0(3, 3) * x) match { case 0 => f1(x, ((-1) + 0)); case 1 => f0((-1), h2impl(2, 3)); case w916 => ({ val v279: Int = 7; 0 } match { case 0 => ((-2) % 2); case 1 => x; case w309 => (0 / 0) }) })
  def f3(x: Int, y: Int): Int = f1((y - (3 / 7)), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[3, N]] }
  type F1[X <: Int, Y <: Int] = F0[SafeDiv[(Tuple1[(-2)] match { case Tuple1[v347] => ((v347 == v347) match { case true => 2 }) }), X], 3]
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(F0[3, 3] * X)] match { case Tuple1[0] => F1[X, ((-1) + 0)]; case Tuple1[1] => F0[(-1), H2[2, 3]]; case Tuple1[w916] => (Tuple1[(Tuple1[7] match { case Tuple1[v279] => ((v279 == v279) match { case true => 0 }) })] match { case Tuple1[0] => SafeMod[(-2), 2]; case Tuple1[1] => X; case Tuple1[w309] => SafeDiv[0, 0] }) }
  type F3[X <: Int, Y <: Int] = F1[(Y - SafeDiv[3, 7]), Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] <: Int = Tuple1[(Y - 0)] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[SafeDiv[2, x_1]] match { case Tuple1[n_2] => ((n_2 == n_2) match { case true => ((n_2 <= 0) match { case true => 3; case false => Resf0_0[(n_2 - 1), SafeMod[3, n_2]] }) }) }) }) }
  type Resf0_0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => Resf0_0[(N - 1), SafeMod[3, N]] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
