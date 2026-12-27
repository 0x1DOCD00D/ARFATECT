package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0293:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h1model((true match { case true => 0; case false => (-1) }))) })
  def f1(x: Int, y: Int): Int = ((3 < (7 - 7)) match { case true => f0(1, (true match { case true => (-2); case false => (-2) })); case false => h1model({ val v176: Int = 7; 0 }) })
  def f2(x: Int, y: Int): Int = (((0 match { case 0 => (-1); case 1 => 7; case w239 => 0 }) == { val v93: Int = 0; 7 }) match { case true => (1 / ((-1) - 2)); case false => x })
  def f3(x: Int, y: Int): Int = { val v759: Int = y; h1model(((-1) match { case 0 => 1; case 1 => (-2); case w980 => 3 })) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), H1[(true match { case true => 0; case false => (-1) })]] }
  type F1[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (3 < (7 - 7)) match { case true => F0[H1, 1, (true match { case true => (-2); case false => (-2) })]; case false => H1[(Tuple1[7] match { case Tuple1[v176] => ((v176 == v176) match { case true => 0 }) })] }
  type F2[X <: Int, Y <: Int] <: Int = ((Tuple1[0] match { case Tuple1[0] => (-1); case Tuple1[1] => 7; case Tuple1[w239] => 0 }) == (Tuple1[0] match { case Tuple1[v93] => ((v93 == v93) match { case true => 7 }) })) match { case true => SafeDiv[1, ((-1) - 2)]; case false => X }
  type F3[H1[_ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[Y] match { case Tuple1[v759] => H1[(Tuple1[(-1)] match { case Tuple1[0] => 1; case Tuple1[1] => (-2); case Tuple1[w980] => 3 })] }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] = H1[3]
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, (-1), 1] =:= 6]
  val closedCheck1 = summon[F3[H1model, 0, 1] =:= 6]
  val closedCheck2 = summon[F3[H1model, 2, 1] =:= 6]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= 6]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= 6]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= 6]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= 6]
