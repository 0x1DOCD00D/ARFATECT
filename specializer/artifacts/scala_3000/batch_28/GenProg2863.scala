package arfatect.gen.batch28

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2863:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((0 % 7) / (2 * (-1)))) })
  def f1(x: Int, y: Int): Int = f0((((-1) == 3) match { case true => x; case false => h2impl(0, 0) }), (-2))
  def f2(x: Int, y: Int): Int = (h1model(h1model(2)) % h2impl(x, (3 match { case 0 => 0; case 1 => 1; case w66 => 7 })))
  def f3(x: Int, y: Int): Int = h2impl(y, ((0 <= 3) match { case true => f1(0, 7); case false => y }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeDiv[SafeMod[0, 7], (2 * (-1))]] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F0[(((-1) == 3) match { case true => X; case false => H2[0, 0] }), (-2)]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeMod[H1[H1[2]], H2[X, (Tuple1[3] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w66] => 7 })]]
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = H2[Y, ((0 <= 3) match { case true => F1[H2, 0, 7]; case false => Y })]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = H2[Y, (Tuple1[H2[0, 0]] match { case Tuple1[n_1] => ((n_1 == n_1) match { case true => ((n_1 <= 0) match { case true => (-2); case false => Resf0_0[(n_1 - 1)] }) }) })]
  type Resf0_0[N <: Int] <: Int = (N <= 0) match { case true => 0; case false => Resf0_0[(N - 1)] }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 5]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 5]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 5]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= (-4)]
  val rtloCheck1 = summon[Resf3_0[H2impl, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 5]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= 14]
