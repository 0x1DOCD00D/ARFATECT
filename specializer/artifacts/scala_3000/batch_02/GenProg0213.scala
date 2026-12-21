package arfatect.gen.batch02

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0213:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), { val v427: Int = h1model(7); ((-2) * 3) }) })
  def f1(x: Int, y: Int): Int = 3
  def f2(x: Int, y: Int): Int = (((false match { case true => 0; case false => 0 }) <= x) match { case true => { val v672: Int = { val v409: Int = 1; 0 }; y }; case false => (((-2) != 0) match { case true => y; case false => (1 / 2) }) })
  def f3(x: Int, y: Int): Int = (h2impl(f2(7, 0), (-2)) - ((2 + 1) % y))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H1[_ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H1, (N - 1), (Tuple1[H1[7]] match { case Tuple1[v427] => ((v427 == v427) match { case true => ((-2) * 3) }) })] }
  type F1[X <: Int, Y <: Int] = 3
  type F2[X <: Int, Y <: Int] <: Int = ((false match { case true => 0; case false => 0 }) <= X) match { case true => (Tuple1[(Tuple1[1] match { case Tuple1[v409] => ((v409 == v409) match { case true => 0 }) })] match { case Tuple1[v672] => Y }); case false => (((-2) != 0) match { case true => Y; case false => SafeDiv[1, 2] }) }
  type F3[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] = (H2[F2[7, 0], (-2)] - SafeMod[(2 + 1), Y])
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[H2[_ <: Int, _ <: Int] <: Int, Y <: Int] = (H2[0, (-2)] - SafeMod[3, Y])
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[H2impl, (-1), 1] =:= 2]
  val closedCheck1 = summon[F3[H2impl, 0, 1] =:= 2]
  val closedCheck2 = summon[F3[H2impl, 2, 1] =:= 2]
  val rtloCheck0 = summon[Resf3_0[H2impl, (-2)] =:= 1]
  val rtloCheck2 = summon[Resf3_0[H2impl, 1] =:= 2]
  val rtloCheck3 = summon[Resf3_0[H2impl, 4] =:= (-1)]
