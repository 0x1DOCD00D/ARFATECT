package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0552:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 7) })
  def f1(x: Int, y: Int): Int = h1model((y * f0(0, 2)))
  def f2(x: Int, y: Int): Int = (((0 - 0) match { case 0 => (-2); case 1 => 0; case w812 => h2impl(3, 2) }) * h1model(1))
  def f3(x: Int, y: Int): Int = f2(((0 match { case 0 => 1; case 1 => 2 }) * (0 match { case 0 => 2; case 1 => 0; case w12 => 0 })), f0((0 * 0), { val v718: Int = 0; 7 }))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 7] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = H1[(Y * F0[0, 2])]
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = ((Tuple1[(0 - 0)] match { case Tuple1[0] => (-2); case Tuple1[1] => 0; case Tuple1[w812] => H2[3, 2] }) * H1[1])
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = F2[H1, H2, ((0 match { case 0 => 1; case 1 => 2 }) * (Tuple1[0] match { case Tuple1[0] => 2; case Tuple1[1] => 0; case Tuple1[w12] => 0 })), F0[(0 * 0), (Tuple1[0] match { case Tuple1[v718] => ((v718 == v718) match { case true => 7 }) })]]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = ((-2) * H1[1])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= 4]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= 4]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= 4]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 4]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 4]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 4]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 4]
