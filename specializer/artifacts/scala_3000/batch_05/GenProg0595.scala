package arfatect.gen.batch05

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0595:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((7 match { case 0 => 0; case 1 => 1; case w942 => 3 }) % a)) })
  def f1(x: Int, y: Int): Int = ((y <= 1) match { case true => f0({ val v871: Int = 2; (-1) }, y); case false => ({ val v409: Int = 2; 0 } / (7 match { case 0 => 0; case 1 => 1; case w25 => 2 })) })
  def f2(x: Int, y: Int): Int = ((((-2) * 3) / ((-1) % 3)) % ((0 <= 3) match { case true => (true match { case true => 0; case false => 1 }); case false => (2 match { case 0 => (-2); case 1 => 7 }) }))
  def f3(x: Int, y: Int): Int = (x * h1model(x))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), SafeMod[(Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w942] => 3 }), A]] }
  type F1[X <: Int, Y <: Int] <: Int = (Y <= 1) match { case true => F0[(Tuple1[2] match { case Tuple1[v871] => ((v871 == v871) match { case true => (-1) }) }), Y]; case false => SafeDiv[(Tuple1[2] match { case Tuple1[v409] => ((v409 == v409) match { case true => 0 }) }), (Tuple1[7] match { case Tuple1[0] => 0; case Tuple1[1] => 1; case Tuple1[w25] => 2 })] }
  type F2[X <: Int, Y <: Int] = SafeMod[SafeDiv[((-2) * 3), SafeMod[(-1), 3]], ((0 <= 3) match { case true => (true match { case true => 0; case false => 1 }); case false => (2 match { case 0 => (-2); case 1 => 7 }) })]
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] = (X * H1[X])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = (2 * H1[2])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 0]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 2]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 2]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 2]
