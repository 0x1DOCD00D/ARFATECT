package arfatect.gen.batch21

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2105:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((1 != 0) match { case true => (0 % 7); case false => h1model(7) })) })
  def f1(x: Int, y: Int): Int = f0(h1model(x), x)
  def f2(x: Int, y: Int): Int = 2
  def f3(x: Int, y: Int): Int = ((y <= 2) match { case true => { val v755: Int = (false match { case true => 1; case false => 7 }); 3 }; case false => (f1(7, 1) * f0(3, 1)) })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), ((1 != 0) match { case true => SafeMod[0, 7]; case false => H1[7] })] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = F0[H1, H1[X], X]
  type F2[X <: Int, Y <: Int] = 2
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (Y <= 2) match { case true => (Tuple1[(false match { case true => 1; case false => 7 })] match { case Tuple1[v755] => 3 }); case false => (F1[H1, 7, 1] * F0[H1, 3, 1]) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = (Y <= 2) match { case true => 3; case false => ((Tuple1[H1[7]] match { case Tuple1[n_c16] => ((n_c16 == n_c16) match { case true => ((n_c16 <= 0) match { case true => 7; case false => Resf0_1[(n_c16 - 1)] }) }) }) * 0) }
  type Resf0_1[N <: Int] <: Int = (N <= 0) match { case true => 0; case false => Resf0_1[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 3]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 3]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 3]
