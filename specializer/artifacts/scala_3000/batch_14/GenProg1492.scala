package arfatect.gen.batch14

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg1492:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), (a * n)) })
  def f1(x: Int, y: Int): Int = ((y + y) * 3)
  def f2(x: Int, y: Int): Int = (((1 <= 1) && (3 == (-1))) match { case true => ((0 <= (-1)) match { case true => (1 * 7); case false => x }); case false => x })
  def f3(x: Int, y: Int): Int = f1(((true match { case true => 1; case false => 0 }) match { case 0 => y; case 1 => h1model(1) }), h2impl((7 / (-2)), { val v93: Int = 3; 1 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (A * N)] }
  type F1[X <: Int, Y <: Int] = ((Y + Y) * 3)
  type F2[X <: Int, Y <: Int] <: Int = ((1 <= 1) && (3 == (-1))) match { case true => ((0 <= (-1)) match { case true => (1 * 7); case false => X }); case false => X }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F1[((true match { case true => 1; case false => 0 }) match { case 0 => Y; case 1 => H1[1] }), H2[SafeDiv[7, (-2)], (Tuple1[3] match { case Tuple1[v93] => ((v93 == v93) match { case true => 1 }) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[H1[1]] match { case Tuple1[x_1] => ((x_1 == x_1) match { case true => (Tuple1[H2[(-3), 1]] match { case Tuple1[y_2] => ((y_2 == y_2) match { case true => ((y_2 + y_2) * 3) }) }) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-60)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-60)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-60)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= (-60)]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-60)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-60)]
  val rtloCheck3 = summon[Resf3_0[H1model, H2impl, 4] =:= (-60)]
