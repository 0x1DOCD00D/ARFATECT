package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2842:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v806: Int = (7 match { case 0 => 0; case 1 => (-1) }); v806 }) })
  def f1(x: Int, y: Int): Int = f0(0, ({ val v895: Int = 0; (-2) } / (-1)))
  def f2(x: Int, y: Int): Int = { val v997: Int = (y - (1 / 7)); 1 }
  def f3(x: Int, y: Int): Int = h2impl(((3 < 1) match { case true => h1model(1); case false => x }), y)

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(7 match { case 0 => 0; case 1 => (-1) })] match { case Tuple1[v806] => v806 })] }
  type F1[X <: Int, Y <: Int] = F0[0, SafeDiv[(Tuple1[0] match { case Tuple1[v895] => ((v895 == v895) match { case true => (-2) }) }), (-1)]]
  type F2[X <: Int, Y <: Int] <: Int = Tuple1[(Y - SafeDiv[1, 7])] match { case Tuple1[v997] => ((v997 == v997) match { case true => 1 }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[((3 < 1) match { case true => H1[1]; case false => X }), Y]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[2, Y]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-4)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 5]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 8]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 5]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 2]
