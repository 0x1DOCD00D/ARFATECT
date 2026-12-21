package arfatect.gen.batch03

import scala.compiletime.ops.int.*
import scala.compiletime.ops.any.{==, !=}
import scala.compiletime.ops.boolean.{&&, ||, !}

object GenProg0391:
  // Value-level Scala 3 program (VLP)
  def h1model(x: Int): Int = x match { case -2 => 1; case -1 => -2; case 0 => -3; case 1 => -2; case 2 => 1; case 3 => 6; case _ => throw new MatchError(x) }
  def h2impl(a: Int, b: Int): Int = a * 3 - b
  def f0(n: Int, a: Int): Int = ((n <= 0) match { case true => a; case false => f0((n - 1), h2impl((7 * (-1)), h2impl(0, 0))) })
  def f1(x: Int, y: Int): Int = (({ val v114: Int = 0; (-2) } != { val v874: Int = (-1); (-1) }) match { case true => ((true match { case true => 0; case false => 7 }) * 0); case false => y })
  def f2(x: Int, y: Int): Int = ((1 == y) match { case true => h2impl(x, (-2)); case false => { val v214: Int = y; x } })
  def f3(x: Int, y: Int): Int = ((-1) % (-1))

  // Type-level Scala 3 program (open TLP + specialized RTLO)
  final class NoValue
  type Stuck[X] <: Int = X match { case NoValue => Nothing }
  type SafeDiv[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A / B }
  type SafeMod[A <: Int, B <: Int] <: Int = (B == 0) match { case true => Stuck[0]; case false => A % B }
  type F0[H2[_ <: Int, _ <: Int] <: Int, N <: Int, A <: Int] <: Int = (N <= 0) match { case true => A; case false => F0[H2, (N - 1), H2[(7 * (-1)), H2[0, 0]]] }
  type F1[X <: Int, Y <: Int] <: Int = ((Tuple1[0] match { case Tuple1[v114] => ((v114 == v114) match { case true => (-2) }) }) != (Tuple1[(-1)] match { case Tuple1[v874] => ((v874 == v874) match { case true => (-1) }) })) match { case true => ((true match { case true => 0; case false => 7 }) * 0); case false => Y }
  type F2[H2[_ <: Int, _ <: Int] <: Int, X <: Int, Y <: Int] <: Int = (1 == Y) match { case true => H2[X, (-2)]; case false => (Tuple1[Y] match { case Tuple1[v214] => X }) }
  type F3[X <: Int, Y <: Int] = SafeMod[(-1), (-1)]
  type H1model[K0 <: Int] <: Int = K0 match { case (-2) => 1; case (-1) => (-2); case 0 => (-3); case 1 => (-2); case 2 => 1; case 3 => 6 }
  type H2impl[A <: Int, B <: Int] = ((A * 3) - B)
  type Resf3_0[Y <: Int] = 0
  
  // Compile-time obligations (closed TLP + specialized RTLO)
  val closedCheck0 = summon[F3[(-1), 1] =:= 0]
  val closedCheck1 = summon[F3[0, 1] =:= 0]
  val closedCheck2 = summon[F3[2, 1] =:= 0]
  val rtloCheck0 = summon[Resf3_0[(-2)] =:= 0]
  val rtloCheck1 = summon[Resf3_0[0] =:= 0]
  val rtloCheck2 = summon[Resf3_0[1] =:= 0]
  val rtloCheck3 = summon[Resf3_0[4] =:= 0]
