package arfatect.gen.batch27

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2770:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v350: Int = (0 match { case 0 => 7; case 1 => 3 }); 3 }) })
  def f1(x: Int, y: Int): Int = ((!(!true)) match { case true => (7 % 0); case false => x })
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = { val v250: Int = (h1model(0) - h2impl(0, 2)); h1model(y) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(0 match { case 0 => 7; case 1 => 3 })] match { case Tuple1[v350] => 3 })] }
  type F1[X <: Int, Y <: Int] <: Int = ![![true]] match { case true => SafeMod[7, 0]; case false => X }
  type F2[X <: Int, Y <: Int] = Y
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(H1[0] - H2[0, 2])] match { case Tuple1[v250] => ((v250 == v250) match { case true => H1[Y] }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(H1[0] - H2[0, 2])] match { case Tuple1[v250_1] => ((v250_1 == v250_1) match { case true => H1[Y] }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[H1model, H2impl, (-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[H1model, H2impl, 0] =:= (-3)]
  val rtloCheck2 = summon[Resf3_0[H1model, H2impl, 1] =:= (-2)]
