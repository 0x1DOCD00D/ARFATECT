package arfatect.gen.batch08

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0894:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), ((2 - 0) match { case 0 => (true match { case true => 0; case false => 3 }); case 1 => a; case w676 => a })) })
  def f1(x: Int, y: Int): Int = ((f0(1, 0) != (0 + 3)) match { case true => (((-2) + 2) + f0((-1), 0)); case false => h2impl(f0(0, (-1)), y) })
  def f2(x: Int, y: Int): Int = (f1((-1), x) match { case 0 => { val v451: Int = (-2); 1 }; case 1 => 7; case w661 => (0 % f1(0, 7)) })
  def f3(x: Int, y: Int): Int = { val v939: Int = (false match { case true => ((-2) / (-2)); case false => (-2) }); v939 }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), (Tuple1[(2 - 0)] match { case Tuple1[0] => (true match { case true => 0; case false => 3 }); case Tuple1[1] => A; case Tuple1[w676] => A })] }
  type F1[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (F0[1, 0] != (0 + 3)) match { case true => (((-2) + 2) + F0[(-1), 0]); case false => H2[F0[0, (-1)], Y] }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[F1[H2, (-1), X]] match { case Tuple1[0] => (Tuple1[(-2)] match { case Tuple1[v451] => ((v451 == v451) match { case true => 1 }) }); case Tuple1[1] => 7; case Tuple1[w661] => SafeMod[0, F1[H2, 0, 7]] }
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[(false match { case true => SafeDiv[(-2), (-2)]; case false => (-2) })] match { case Tuple1[v939] => v939 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = (-2)
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= (-2)]
  val closedCheck1 = summon[F3[0, 1] =:= (-2)]
  val closedCheck2 = summon[F3[2, 1] =:= (-2)]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= (-2)]
  val rtloCheck1 = summon[Resf3_0[0] =:= (-2)]
  val rtloCheck2 = summon[Resf3_0[1] =:= (-2)]
  val rtloCheck3 = summon[Resf3_0[4] =:= (-2)]
