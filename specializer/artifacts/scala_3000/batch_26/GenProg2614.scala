package arfatect.gen.batch26

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg2614:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), n) })
  def f1(x: Int, y: Int): Int = f0({ val v118: Int = 1; (0 + 0) }, ({ val v675: Int = 1; 7 } - { val v500: Int = (-1); 0 }))
  def f2(x: Int, y: Int): Int = y
  def f3(x: Int, y: Int): Int = (0 match { case 0 => ({ val v874: Int = (-2); 3 } match { case 0 => 0; case 1 => (1 match { case 0 => 0; case 1 => 2; case w519 => (-2) }); case w854 => (0 + 3) }); case 1 => y; case w609 => 1 })

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[(N - 1), N] }
  type F1[X <: Int, Y <: Int] = F0[(Tuple1[1] match { case Tuple1[v118] => ((v118 == v118) match { case true => (0 + 0) }) }), ((Tuple1[1] match { case Tuple1[v675] => ((v675 == v675) match { case true => 7 }) }) - (Tuple1[(-1)] match { case Tuple1[v500] => ((v500 == v500) match { case true => 0 }) }))]
  type F2[X <: Int, Y <: Int] = Y
  type F3[X <: Int, Y <: Int] <: Int = Tuple1[0] match { case Tuple1[0] => (Tuple1[(Tuple1[(-2)] match { case Tuple1[v874] => ((v874 == v874) match { case true => 3 }) })] match { case Tuple1[0] => 0; case Tuple1[1] => (Tuple1[1] match { case Tuple1[0] => 0; case Tuple1[1] => 2; case Tuple1[w519] => (-2) }); case Tuple1[w854] => (0 + 3) }); case Tuple1[1] => Y; case Tuple1[w609] => 1 }
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 3
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 3]
  val closedCheck1 = summon[F3[0, 1] =:= 3]
  val closedCheck2 = summon[F3[2, 1] =:= 3]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 3]
  val rtloCheck1 = summon[Resf3_0[0] =:= 3]
  val rtloCheck2 = summon[Resf3_0[1] =:= 3]
  val rtloCheck3 = summon[Resf3_0[4] =:= 3]
