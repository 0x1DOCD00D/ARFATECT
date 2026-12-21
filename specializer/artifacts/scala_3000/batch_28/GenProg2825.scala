package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2825:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (h1model(1) match { case 0 => { val v28: Int = 3; 1 }; case 1 => (2 - (-1)); case w490 => n })) })
  def f1(x: Int, y: Int): Int = y
  def f2(x: Int, y: Int): Int = ((x <= { val v955: Int = (-2); (-2) }) match { case true => y; case false => x })
  def f3(x: Int, y: Int): Int = (f1(h2impl((-1), 0), (7 match { case 0 => 7; case 1 => 7; case w998 => 0 })) * ((2 != (-2)) match { case true => (7 * (-1)); case false => h1model(3) }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[1]] match { case Tuple1[0] => (Tuple1[3] match { case Tuple1[v28] => ((v28 == v28) match { case true => 1 }) }); case Tuple1[1] => (2 - (-1)); case Tuple1[w490] => N })] }
  type F1[X <: Int, Y <: Int] = Y
  type F2[X <: Int, Y <: Int] <: Int = (X <= (Tuple1[(-2)] match { case Tuple1[v955] => ((v955 == v955) match { case true => (-2) }) })) match { case true => Y; case false => X }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (F1[H2[(-1), 0], (Tuple1[7] match { case Tuple1[0] => 7; case Tuple1[1] => 7; case Tuple1[w998] => 0 })] * ((2 != (-2)) match { case true => (7 * (-1)); case false => H1[3] }))
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = ((Tuple1[H2[(-1), 0]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => 0 }) }) * (-7))
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 0]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 0]
