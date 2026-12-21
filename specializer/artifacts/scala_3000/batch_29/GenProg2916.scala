package arfatect.gen.batch29

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2916:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), 2) })
  def f1(x: Int, y: Int): Int = ((-1) + 0)
  def f2(x: Int, y: Int): Int = (2 match { case 0 => (h1model(0) + 0); case 1 => (((-2) < (-2)) match { case true => h1model(1); case false => (false match { case true => 0; case false => 1 }) }); case w177 => (x match { case 0 => h2impl((-2), 3); case 1 => { val v913: Int = (-2); 0 }; case w711 => h1model(2) }) })
  def f3(x: Int, y: Int): Int = { val v579: Int = (f2((-1), 2) - 3); (-1) }

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), 2] }
  type F1[X <: Int, Y <: Int] = ((-1) + 0)
  type F2[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[2] match { case Tuple1[0] => (H1[0] + 0); case Tuple1[1] => (((-2) < (-2)) match { case true => H1[1]; case false => (false match { case true => 0; case false => 1 }) }); case Tuple1[w177] => (Tuple1[X] match { case Tuple1[0] => H2[(-2), 3]; case Tuple1[1] => (Tuple1[(-2)] match { case Tuple1[v913] => ((v913 == v913) match { case true => 0 }) }); case Tuple1[w711] => H1[2] }) }
  type F3[H1[_ <: Int] <: Int, H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = Tuple1[(F2[H1, H2, (-1), 2] - 3)] match { case Tuple1[v579] => ((v579 == v579) match { case true => (-1) }) }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H1[_ <: Int] <: Int, Y <: Int] <: Int = Tuple1[(H1[2] - 3)] match { case Tuple1[v579_1] => ((v579_1 == v579_1) match { case true => (-1) }) }
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H1model, H2impl, (-1), 1] =:= (-1)]
  val closedCheck1 = summon[F3[H1model, H2impl, 0, 1] =:= (-1)]
  val closedCheck2 = summon[F3[H1model, H2impl, 2, 1] =:= (-1)]
  val rtloCheck0 = summon[Resf3_0[H1model, (-2)] =:= (-1)]
  val rtloCheck1 = summon[Resf3_0[H1model, 0] =:= (-1)]
  val rtloCheck2 = summon[Resf3_0[H1model, 1] =:= (-1)]
  val rtloCheck3 = summon[Resf3_0[H1model, 4] =:= (-1)]
