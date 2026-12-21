package arfatect.gen.batch25

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2568:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v569: Int = 2; (1 * 0) }) })
  def f1(x: Int, y: Int): Int = (h2impl(3, (7 match { case 0 => 0; case 1 => 0 })) / (h1model(2) % (0 match { case 0 => 3; case 1 => 7; case w53 => 7 })))
  def f2(x: Int, y: Int): Int = ((-2) * ((0 != 0) match { case true => (2 - (-2)); case false => 0 }))
  def f3(x: Int, y: Int): Int = (({ val v379: Int = (-2); 1 } / x) match { case 0 => 1; case 1 => x; case w856 => 3 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[2] match { case Tuple1[v569] => ((v569 == v569) match { case true => (1 * 0) }) })] }
  type F1[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = SafeDiv[H2[3, (7 match { case 0 => 0; case 1 => 0 })], SafeMod[H1[2], (Tuple1[0] match { case Tuple1[0] => 3; case Tuple1[1] => 7; case Tuple1[w53] => 7 })]]
  type F2[X <: Int, Y <: Int] = ((-2) * ((0 != 0) match { case true => (2 - (-2)); case false => 0 }))
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[SafeDiv[(Tuple1[(-2)] match { case Tuple1[v379] => ((v379 == v379) match { case true => 1 }) }), X]] match { case Tuple1[0] => 1; case Tuple1[1] => X; case Tuple1[w856] => 3 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 1
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 1]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 1]
  val rtloCheck1 = summon[Resf3_0[0] =:= 1]
  val rtloCheck2 = summon[Resf3_0[1] =:= 1]
  val rtloCheck3 = summon[Resf3_0[4] =:= 1]
